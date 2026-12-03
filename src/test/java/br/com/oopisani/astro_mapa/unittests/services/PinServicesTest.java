package br.com.oopisani.astro_mapa.unittests.services;

import br.com.oopisani.astro_mapa.data.dto.PinDTO;
import br.com.oopisani.astro_mapa.exception.RequiredObjectIsNullException;
import br.com.oopisani.astro_mapa.model.Pin;
import br.com.oopisani.astro_mapa.repository.PinRepository;
import br.com.oopisani.astro_mapa.services.PinServices;
import br.com.oopisani.astro_mapa.unittests.mapper.mocks.MockPin;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;

import java.awt.print.Book;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

// Cria a instância da classe para teste e reutiliza
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@ExtendWith(MockitoExtension.class)
class PinServicesTest {

    MockPin input;

    // @InjectMocks -> Cria instância da classe e injeta @Mock nela
    @InjectMocks
    private PinServices service;
    // @Mock -> Cria mock
    @Mock
    // Para implementarmos JPARepository (métodos oficiais do JPA)
            PinRepository repository;

    // @BeforeEach -> Vai ser executado antes dos métodos com @Test
    @BeforeEach
    void setUp() {
        // Inicializa input
        input = new MockPin();
        // Método static openMocks que l
        //  ê os atributos dessa classe (this) +
        // Procura as anottations para construir os objetos falsos (mocks) e fazer as injeções
        MockitoAnnotations.openMocks(this);
    }

    // DINÂMICA MOCKITO:::
    @Test
    void findById() {
        // Declara obj do tipo Book com uma entidade book mockada
        Pin pin = input.mockEntity(1);
        pin.setId(1L);
        // REGRA mockito. Não retorna resultado, apenas define regras nos testes.
        //"Quando o método findById tiver parâmetro=1 então retorna esse book criado aqui"
        when(repository.findById(1L)).thenReturn(Optional.of(pin));

        // Ele vai tentar ir no banco (dentro do método findById em Service) buscar a pessoa (repository.findById).
        // O Mockito percebe isso, lembra do treinamento (o when) e joga aquele obj Book na mão do service.
        // Retornamos um PersonDTO (convertido de entidade para DTO pelo PersonServices)
        PinDTO result = service.findById(1L);

        // Garantir que o meu service não devolveu um objeto vazio e que o ID não se perdeu no caminho:
        assertNotNull(result);
        assertNotNull(result.getId());
        assertNotNull(result.getLinks());

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> "self".equals(link.getRel().value())
                        && link.getHref().endsWith("/api/v1/pins/1")
                        && "GET".equals(link.getType())

                ));

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> "findAll".equals(link.getRel().value())
                        && link.getHref().endsWith("/api/v1/pins")
                        && "GET".equals(link.getType())

                )

        );

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> "create".equals(link.getRel().value())
                        && link.getHref().endsWith("/api/v1/pins")
                        && "POST".equals(link.getType())
                )
        );

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> "update".equals(link.getRel().value())
                        && link.getHref().endsWith("/api/v1/pins")
                        && "PUT".equals(link.getType())
                )
        );

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> "delete".equals(link.getRel().value())
                        && link.getHref().endsWith("/api/v1/pins/1")
                        && "DELETE".equals(link.getType())
                )
        );

        // Após testes OK, conferir por fim se o resultado é igual ao esperado:

        assertEquals(Long.valueOf(1L), result.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), result.getCreatedAt());
        assertEquals(true, result.getEasyAccess());
        assertEquals(-27.6D, result.getLatitude());
        assertEquals("Praia/Litoral", result.getLocationType());
        assertEquals(-48.6D, result.getLongitude());
        assertEquals("Name1", result.getName());
        assertEquals(true, result.getSafe());
        assertEquals("Moment1", result.getSignificantMoment());
        assertEquals("Boa", result.getStarVisibility());
        assertEquals(true, result.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), result.getUapSightingDateTime());
        assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), result.getObservedAt());
    }

    @Test
    void create() {

        Pin pin = input.mockEntity(1);
        Pin persisted = pin;

        // Garante que number será long
        persisted.setId(1L);

        PinDTO dto = input.mockDTO(1);

        // REGRA MOCKITO: "Quando o service chamar repository.save()
        // criando a entidade que ele acabou de converter a partir do DTO, intercepta save() e faz ele RETORNAR o objeto 'persisted' (que já tem ID).
        // when(repository.save(book)).thenReturn(persisted);
        // Usamos any() porque o Service instancia uma nova entidade (com novo endereço de memória e data):
        when(repository.save(any(Pin.class))).thenReturn(persisted);

        // De acordo com as regras de create, passamos um dto. E lá dentro terá conversões.
        var result = service.create(dto);


        assertNotNull(result);
        assertNotNull(result.getId());
        assertNotNull(result.getLinks());

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> "self".equals(link.getRel().value())
                        && link.getHref().endsWith("/api/v1/pins/1")
                        && "GET".equals(link.getType())

                ));

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> "findAll".equals(link.getRel().value())
                        && link.getHref().endsWith("/api/v1/pins")
                        && "GET".equals(link.getType())

                )

        );

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> "create".equals(link.getRel().value())
                        && link.getHref().endsWith("/api/v1/pins")
                        && "POST".equals(link.getType())
                )
        );

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> "update".equals(link.getRel().value())
                        && link.getHref().endsWith("/api/v1/pins")
                        && "PUT".equals(link.getType())
                )
        );

        assertTrue(result.getLinks().stream()
                .anyMatch(link -> "delete".equals(link.getRel().value())
                        && link.getHref().endsWith("/api/v1/pins/1")
                        && "DELETE".equals(link.getType())
                )
        );
        // Após testes OK, conferir por fim se o resultado é igual ao esperado:

        assertEquals(Long.valueOf(1L), result.getId());
        assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), result.getCreatedAt());
        assertEquals(true, result.getEasyAccess());
        assertEquals(-27.6D, result.getLatitude());
        assertEquals("Praia/Litoral", result.getLocationType());
        assertEquals(-48.6D, result.getLongitude());
        assertEquals("Name1", result.getName());
        assertEquals(true, result.getSafe());
        assertEquals("Moment1", result.getSignificantMoment());
        assertEquals("Boa", result.getStarVisibility());
        assertEquals(true, result.getUapSighting());
        assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), result.getUapSightingDateTime());
        assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), result.getObservedAt());
    }

        @Test
        // assertThrows = um método usado em testes unitários para verificar se um bloco de código lança o tipo correto de exceção.
        // 1o argumento = o tipo de exceção que você espera que acontença
        // 2o argumento = um bloco de código que deve gerar essa falha
        void testCreateWithNullPin () {
            Exception exception = assertThrows(RequiredObjectIsNullException.class,
                    () -> {
                        service.create(null);
                    });

            String expectedMessage = "It is not allowed to persist a null object!";
            String actualMessage = exception.getMessage();
            // Função de asserção, veirfica uma condição ou expressão booleana
            // Se o valor passado como argumento for true, o teste passa sem problemas. se false, não passa.
            assertTrue(actualMessage.contains(expectedMessage));

        }


        @Test
        void update () {

            // Cria o obj simulando como ele está no banco
            Pin pin = input.mockEntity(1);
            // Cria um objeto simulando como ele deve sair APÓS ser salvo
            Pin persisted = pin;
            persisted.setId(1L);

            // Cria O DTO com os dados novos que vieram da requisição
            PinDTO dto = input.mockDTO(1);

            // Simula a ida ao banco. Quando o Service buscar pelo ID 1, o Mockito entrega o objeto 'pin'.
            when(repository.findById(1L)).thenReturn(Optional.of(pin));
            // O Service vai alterar este mesmo objeto 'pin' na memória (usando os setters).
            // Quando ele tentar salvar essa entidade, o Mockito intercepta a ação e retorna o objeto 'persisted'."
            // P.S: Induzindo um comportamento, forçando o mock a devolver 'persisted' ao receber o 'pin'.
            when(repository.save(pin)).thenReturn(persisted);
            //  Executa a chamada do método. O resultado final transformado para DTO será guardado em 'result'.
            var result = service.update(dto);

            assertNotNull(result);
            assertNotNull(result.getId());
            assertNotNull(result.getLinks());

            assertTrue(result.getLinks().stream()
                    .anyMatch(link -> "self".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins/1")
                            && "GET".equals(link.getType())

                    ));

            assertTrue(result.getLinks().stream()
                    .anyMatch(link -> "findAll".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins")
                            && "GET".equals(link.getType())

                    )

            );

            assertTrue(result.getLinks().stream()
                    .anyMatch(link -> "create".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins")
                            && "POST".equals(link.getType())
                    )
            );

            assertTrue(result.getLinks().stream()
                    .anyMatch(link -> "update".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins")
                            && "PUT".equals(link.getType())
                    )
            );

            assertTrue(result.getLinks().stream()
                    .anyMatch(link -> "delete".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins/1")
                            && "DELETE".equals(link.getType())
                    )
            );

            assertEquals(Long.valueOf(1L), result.getId());

            assertEquals("Praia/Litoral", result.getLocationType());
            assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), result.getCreatedAt());
            assertEquals(true, result.getEasyAccess());
            assertEquals(-27.6D, result.getLatitude());
            assertEquals(-48.6D, result.getLongitude());
            assertEquals("Name1", result.getName());
            assertEquals(true, result.getSafe());
            assertEquals("Moment1", result.getSignificantMoment());
            assertEquals("Boa", result.getStarVisibility());
            assertEquals(true, result.getUapSighting());
            assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), result.getUapSightingDateTime());
            assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), result.getObservedAt());

        }


        @Test
        // assertThrows = um método usado em testes unitários para verificar se um bloco de código lança o tipo correto de exceção.
        // 1o argumento = o tipo de exceção que você espera que acontença
        // 2o argumento = um bloco de código que deve gerar essa falha
        void testUpdateWithNullPerson () {
            // A lambda está implementando o método abstrato execute() da interface Executable
            Exception exception = assertThrows(RequiredObjectIsNullException.class, () -> {
                service.update(null);
            });

            String expectedMessage = "It is not allowed to persist a null object!";
            String actualMessage = exception.getMessage();

            // Função de asserção, veirfica uma condição ou expressão booleana
            // Se o valor passado como argumento for true, o teste passa sem problemas. se false, não passa.
            assertTrue(actualMessage.contains(expectedMessage));
        }


        @Test
        void delete () {
            Pin pin = input.mockEntity(1);
            pin.setId(1L);
            when(repository.findById(1L)).thenReturn(Optional.of(pin));
            service.delete(1L);

            verify(repository, times(1)).findById(anyLong());
            // any(Pin.class) = "Argument Matcher. Significa qualquer obj do tipo Pin"
            verify(repository, times(1)).delete(any(Pin.class));
            verifyNoMoreInteractions(repository);
        }

        @Test
        void findAll () {
            List<Pin> list = input.mockEntityList();
            // Regra do Mock: usa any(Sort.class) porque o service busca ordenado por id (ASC)
            when(repository.findAll(any(Sort.class))).thenReturn(list);

            List<PinDTO> pins = service.findAll();

            assertNotNull(pins);
            assertEquals(14, pins.size());

            var pinOne = pins.get(1);

            assertNotNull(pinOne);
            assertNotNull(pinOne.getId());
            assertNotNull(pinOne.getLinks());

            assertTrue(pinOne.getLinks().stream()
                    .anyMatch(link -> "self".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins/1")
                            && "GET".equals(link.getType())

                    ));

            assertTrue(pinOne.getLinks().stream()
                    .anyMatch(link -> "findAll".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins")
                            && "GET".equals(link.getType())

                    )

            );

            assertTrue(pinOne.getLinks().stream()
                    .anyMatch(link -> "create".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins")
                            && "POST".equals(link.getType())
                    )
            );

            assertTrue(pinOne.getLinks().stream()
                    .anyMatch(link -> "update".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins")
                            && "PUT".equals(link.getType())
                    )
            );

            assertTrue(pinOne.getLinks().stream()
                    .anyMatch(link -> "delete".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins/1")
                            && "DELETE".equals(link.getType())
                    )
            );

            // Após testes OK, conferir por fim se o resultado é igual ao esperado:

            assertEquals(Long.valueOf(1L), pinOne.getId());
            assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), pinOne.getCreatedAt());
            assertEquals(true, pinOne.getEasyAccess());
            assertEquals(-27.6D, pinOne.getLatitude());
            assertEquals("Praia/Litoral", pinOne.getLocationType());
            assertEquals(-48.6D, pinOne.getLongitude());
            assertEquals("Name1", pinOne.getName());
            assertEquals(true, pinOne.getSafe());
            assertEquals("Moment1", pinOne.getSignificantMoment());
            assertEquals("Boa", pinOne.getStarVisibility());
            assertEquals(true, pinOne.getUapSighting());
            assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), pinOne.getUapSightingDateTime());
            assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), pinOne.getObservedAt());



            var pinFour = pins.get(4);

            assertNotNull(pinFour);
            assertNotNull(pinFour.getId());
            assertNotNull(pinFour.getLinks());

            assertTrue(pinFour.getLinks().stream()
                    .anyMatch(link -> "self".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins/4")
                            && "GET".equals(link.getType())

                    ));

            assertTrue(pinFour.getLinks().stream()
                    .anyMatch(link -> "findAll".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins")
                            && "GET".equals(link.getType())

                    )

            );

            assertTrue(pinFour.getLinks().stream()
                    .anyMatch(link -> "create".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins")
                            && "POST".equals(link.getType())
                    )
            );

            assertTrue(pinFour.getLinks().stream()
                    .anyMatch(link -> "update".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins")
                            && "PUT".equals(link.getType())
                    )
            );

            assertTrue(pinFour.getLinks().stream()
                    .anyMatch(link -> "delete".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins/4")
                            && "DELETE".equals(link.getType())
                    )
            );

            // Após testes OK, conferir por fim se o resultado é igual ao esperado:

            assertEquals(Long.valueOf(4L), pinFour.getId());
            assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), pinFour.getCreatedAt());
            assertEquals(true, pinFour.getEasyAccess());
            assertEquals(-27.6D, pinFour.getLatitude());
            assertEquals("Praia/Litoral", pinFour.getLocationType());
            assertEquals(-48.6D, pinFour.getLongitude());
            assertEquals("Name4", pinFour.getName());
            assertEquals(true, pinFour.getSafe());
            assertEquals("Moment4", pinFour.getSignificantMoment());
            assertEquals("Boa", pinFour.getStarVisibility());
            assertEquals(true, pinFour.getUapSighting());
            assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), pinOne.getUapSightingDateTime());
            assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), pinOne.getObservedAt());


            var pinSeven = pins.get(7);

            assertNotNull(pinSeven);
            assertNotNull(pinSeven.getId());
            assertNotNull(pinSeven.getLinks());

            assertTrue(pinSeven.getLinks().stream()
                    .anyMatch(link -> "self".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins/7")
                            && "GET".equals(link.getType())

                    ));

            assertTrue(pinSeven.getLinks().stream()
                    .anyMatch(link -> "findAll".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins")
                            && "GET".equals(link.getType())

                    )

            );

            assertTrue(pinSeven.getLinks().stream()
                    .anyMatch(link -> "create".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins")
                            && "POST".equals(link.getType())
                    )
            );

            assertTrue(pinSeven.getLinks().stream()
                    .anyMatch(link -> "update".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins")
                            && "PUT".equals(link.getType())
                    )
            );

            assertTrue(pinSeven.getLinks().stream()
                    .anyMatch(link -> "delete".equals(link.getRel().value())
                            && link.getHref().endsWith("/api/v1/pins/7")
                            && "DELETE".equals(link.getType())
                    )
            );

            assertEquals(Long.valueOf(7L), pinSeven.getId());
            assertEquals(LocalDateTime.of(2026, 1, 1, 0, 0), pinSeven.getCreatedAt());
            assertEquals(true, pinSeven.getEasyAccess());
            assertEquals(-27.6D, pinSeven.getLatitude());
            assertEquals("Praia/Litoral", pinSeven.getLocationType());
            assertEquals(-48.6D, pinSeven.getLongitude());
            assertEquals("Name7", pinSeven.getName());
            assertEquals(true, pinSeven.getSafe());
            assertEquals("Moment7", pinSeven.getSignificantMoment());
            assertEquals("Boa", pinSeven.getStarVisibility());
            assertEquals(true, pinSeven.getUapSighting());
            assertEquals(LocalDateTime.of(2026, 11, 6, 0, 0), pinSeven.getUapSightingDateTime());
            assertEquals(LocalDateTime.of(2026, 1, 2, 4, 0), pinSeven.getObservedAt());

        }
    }
