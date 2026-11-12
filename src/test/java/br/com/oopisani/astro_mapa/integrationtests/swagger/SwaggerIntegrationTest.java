package br.com.oopisani.astro_mapa.integrationtests.swagger;

import br.com.oopisani.astro_mapa.config.TestConfigs;
import br.com.oopisani.astro_mapa.integrationtests.testcontainers.AbstractIntegrationTest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertTrue;

// faz o Spring iniciar o servidor web usando
// a porta definida pela configuração da aplicação.
// O Spring resolve essa configuração através do Environment.
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT,
        properties = {"ADMIN_KEY=qualquercoisa"})
class SwaggerIntegrationTest extends AbstractIntegrationTest {


    @Test
    void shouldDisplaySwaggerUIPage() {
        var content = given()
                .basePath("/swagger-ui/index.html")
                .port(TestConfigs.SERVER_PORT)
                .when()
                .get()
                .then()
                .statusCode(200)
                .extract()
                .body()
                .asString();

        assertTrue(content.contains("Swagger UI"));
    }

}