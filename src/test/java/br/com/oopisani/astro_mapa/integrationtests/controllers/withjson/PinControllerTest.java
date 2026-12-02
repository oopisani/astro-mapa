package br.com.oopisani.astro_mapa.integrationtests.controllers.withjson;

import br.com.oopisani.astro_mapa.config.TestConfigs;
import br.com.oopisani.astro_mapa.data.dto.PinDTO;
import br.com.oopisani.astro_mapa.integrationtests.testcontainers.AbstractIntegrationTest;
import br.com.oopisani.astro_mapa.unittests.mapper.mocks.MockPin;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.jayway.jsonpath.spi.cache.CacheProvider;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cache.CacheManager;
import org.springframework.http.MediaType;

import java.time.LocalDateTime;
import java.util.Arrays;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PinControllerTest extends AbstractIntegrationTest {

    @Value("${ADMIN_KEY}")
    private String adminKey;
    private static RequestSpecification specification;
    private static ObjectMapper objectMapper;
    private static PinDTO pin;
    private static MockPin mock;



    @BeforeAll
    static void setUp() {
        // Inicializa o conversor de JSON
        objectMapper = new ObjectMapper();
        // Capacita o Jackson para lidar com LocalDateTime em /test/java
        objectMapper.findAndRegisterModules();
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        // e diz para ele ignorar propriedades desconhecidas que o servidor mande a mais
        objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        mock = new MockPin();
        pin = new PinDTO();
    }

    @Autowired
    private CacheManager cacheManager;

    @BeforeEach
    void resetRateLimit() {
        // Esvazia a memória do Bucket4j antes de cada teste (zera os contadores)
        var cache = cacheManager.getCache("pinsCache");
        if (cache != null) {
            cache.clear();
        }
    }

    @Test
    @Order(1)
    void create() throws JsonProcessingException {
       pin = mock.mockDTO(1);
        // Constrói as regras da requisição HTTP (cabeçalhos, porta, filtros de log, endpoint base)
        specification = new RequestSpecBuilder()
                .addHeader(TestConfigs.HEADER_PARAM_ORIGIN,
                        TestConfigs.ORIGIN_GITHUB)
                .setBasePath("/api/v1/pins")
                .setPort(TestConfigs.SERVER_PORT)
                .addFilter(new RequestLoggingFilter(LogDetail.ALL))
                .addFilter(new ResponseLoggingFilter(LogDetail.ALL))
                .build();

        // Executa o POST real na API enviando o objeto 'pin' como JSON no corpo da requisição
        var content = given(specification)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(pin)
                .when()
                .post()
                .then()
                .statusCode(200) // Valida que a API respondeu com sucesso (HTTP 200)
                .extract()
                .body()
                .asString();

        // Converte o texto JSON que voltou do servidor de volta para um objeto Java (PersonDTO)
        PinDTO createdPin =  objectMapper.readValue(content, PinDTO.class);

        // Atualiza a variável global com o objeto que voltou do banco (agora contendo o ID gerado)
        // para que os próximos testes (@Order(2), etc.) saibam qual ID consultar/atualizar/deletar.
        pin = createdPin;

        assertNotNull(createdPin.getId());
        assertNotNull(createdPin.getLocationType());
        assertNotNull(createdPin.getLongitude());
        assertNotNull(createdPin.getLatitude());
        assertNotNull(createdPin.getName());
        assertNotNull(createdPin.getSafe());
        assertNotNull(createdPin.getSignificantMoment());
        assertNotNull(createdPin.getUapSighting());

        assertTrue(createdPin.getId() > 0);

        assertEquals(Long.valueOf(1L), createdPin.getId());
        assertEquals("Praia/Litoral", createdPin.getLocationType());
        assertEquals(-27.6D, createdPin.getLatitude());
        assertEquals(-48.6D, createdPin.getLongitude());
        assertEquals("Name1", createdPin.getName());
        assertEquals(true, createdPin.getSafe());
        assertEquals("Moment1", createdPin.getSignificantMoment());
        assertEquals("Boa", createdPin.getStarVisibility());
        assertEquals(true, createdPin.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), createdPin.getUapSightingDateTime());
    }

    @Test
    @Order(2)
    void createWithWrongOrigin() throws JsonProcessingException {

        // Constrói as regras da requisição HTTP (cabeçalhos, porta, filtros de log, endpoint base)
        specification = new RequestSpecBuilder()
                .addHeader(TestConfigs.HEADER_PARAM_ORIGIN,
                        TestConfigs.ORIGIN_GITHUBWRONG)
                .setBasePath("/api/v1/pins")
                .setPort(TestConfigs.SERVER_PORT)
                .addFilter(new RequestLoggingFilter(LogDetail.ALL))
                .addFilter(new ResponseLoggingFilter(LogDetail.ALL))
                .build();

        // Executa o POST real na API enviando o objeto 'pin' como JSON no corpo da requisição
        var content = given(specification)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(pin)
                .when()
                .post()
                .then()
                .statusCode(403) // Forbidden
                .extract()
                .body()
                .asString();

        assertEquals("Invalid CORS request", content);


    }

    @Test
    @Order(3)
    void findById() throws JsonProcessingException {
        specification = new RequestSpecBuilder()
                .addHeader(TestConfigs.HEADER_PARAM_ORIGIN, TestConfigs.ORIGIN_GITHUB)
                .setBasePath("/api/v1/pins")
                .setPort(TestConfigs.SERVER_PORT)
                .addFilter(new RequestLoggingFilter(LogDetail.ALL))
                .addFilter(new ResponseLoggingFilter(LogDetail.ALL))
                .build();

        var content = given(specification)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .pathParam("id", pin.getId())
                .when()
                .get("{id}")
                .then()
                .statusCode(200)
                .extract()
                .body()
                .asString();

        PinDTO createdPin = objectMapper.readValue(content, PinDTO.class);
        pin = createdPin;

        assertNotNull(createdPin.getId());
        assertNotNull(createdPin.getLocationType());
        assertNotNull(createdPin.getLongitude());
        assertNotNull(createdPin.getLatitude());
        assertNotNull(createdPin.getName());
        assertNotNull(createdPin.getSafe());
        assertNotNull(createdPin.getSignificantMoment());
        assertNotNull(createdPin.getUapSighting());

        assertTrue(createdPin.getId() > 0);

        assertEquals(Long.valueOf(1L), createdPin.getId());
        assertEquals("Praia/Litoral", createdPin.getLocationType());
        assertEquals(-27.6D, createdPin.getLatitude());
        assertEquals(-48.6D, createdPin.getLongitude());
        assertEquals("Name1", createdPin.getName());
        assertEquals(true, createdPin.getSafe());
        assertEquals("Moment1", createdPin.getSignificantMoment());
        assertEquals("Boa", createdPin.getStarVisibility());
        assertEquals(true, createdPin.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), createdPin.getUapSightingDateTime());
    }
    @Test
    @Order(4)
    void findByIdWithWrongOrigin() throws JsonProcessingException {
        specification = new RequestSpecBuilder()
                .addHeader(TestConfigs.HEADER_PARAM_ORIGIN, TestConfigs.ORIGIN_GITHUBWRONG)
                .setBasePath("/api/v1/pins")
                .setPort(TestConfigs.SERVER_PORT)
                .addFilter(new RequestLoggingFilter(LogDetail.ALL))
                .addFilter(new ResponseLoggingFilter(LogDetail.ALL))
                .build();

        var content = given(specification)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .pathParam("id", pin.getId())
                .when()
                .get("{id}")
                .then()
                .statusCode(403)
                .extract()
                .body()
                .asString();

        assertEquals("Invalid CORS request", content);
    }

    @Test
    @Order(5)
    void update() throws JsonProcessingException {

        pin.setName("Name2");
        pin.setLocationType("Montanha/Serra");

        specification = new RequestSpecBuilder()
                .addHeader(TestConfigs.HEADER_PARAM_ORIGIN, TestConfigs.ORIGIN_GITHUB)
                .addHeader("X-API-KEY", adminKey)
                .setBasePath("/api/v1/pins")
                .setPort(TestConfigs.SERVER_PORT)
                .addFilter(new RequestLoggingFilter(LogDetail.ALL))
                .addFilter(new ResponseLoggingFilter(LogDetail.ALL))
                .build();

        var content = given(specification)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(pin) //
                .when()
                .put()
                .then()
                .statusCode(200)
                .extract()
                .body()
                .asString();

        var updatedPin = objectMapper.readValue(content, PinDTO.class);
        pin = updatedPin;

        assertEquals(Long.valueOf(1L), updatedPin.getId());
        assertEquals("Montanha/Serra", updatedPin.getLocationType());
        assertEquals(-27.6D, updatedPin.getLatitude());
        assertEquals(-48.6D, updatedPin.getLongitude());
        assertEquals("Name2", updatedPin.getName());
        assertEquals(true, updatedPin.getSafe());
        assertEquals("Moment1", updatedPin.getSignificantMoment());
        assertEquals("Boa", updatedPin.getStarVisibility());
        assertEquals(true, updatedPin.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), updatedPin.getUapSightingDateTime());
    }

    @Test
    @Order(7)
    void delete() {
        specification = new RequestSpecBuilder()
                .addHeader(TestConfigs.HEADER_PARAM_ORIGIN, TestConfigs.ORIGIN_GITHUB)
                .addHeader("X-API-KEY", adminKey)
                .setBasePath("/api/v1/pins")
                .setPort(TestConfigs.SERVER_PORT)
                .addFilter(new RequestLoggingFilter(LogDetail.ALL))
                .addFilter(new ResponseLoggingFilter(LogDetail.ALL))
                .build();

        given(specification)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .pathParam("id", pin.getId())
                .when()
                .delete("{id}")
                .then()
                .statusCode(204);


    }

    @Test
    @Order(6)
    void findAll() throws JsonProcessingException {
        specification = new RequestSpecBuilder()
                .addHeader(TestConfigs.HEADER_PARAM_ORIGIN, TestConfigs.ORIGIN_GITHUB)
                .addHeader("X-API-KEY", adminKey)
                .setBasePath("/api/v1/pins")
                .setPort(TestConfigs.SERVER_PORT)
                .addFilter(new RequestLoggingFilter(LogDetail.ALL))
                .addFilter(new ResponseLoggingFilter(LogDetail.ALL))
                .build();

        var content = given(specification)
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .when()
                .get()
                .then()
                .statusCode(200)
                .extract()
                .body()
                .asString();

        PinDTO[] pinDTOS = objectMapper.readValue(content, PinDTO[].class);

        PinDTO foundPin = pinDTOS[0];

        assertNotNull(foundPin.getId());
        assertEquals(pin.getId(), foundPin.getId());
        assertEquals("Name2", foundPin.getName());
        assertEquals("Montanha/Serra", foundPin.getLocationType());
    }


}
