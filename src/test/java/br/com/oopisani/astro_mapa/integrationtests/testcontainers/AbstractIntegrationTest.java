package br.com.oopisani.astro_mapa.integrationtests.testcontainers;

import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;
import org.springframework.test.context.ContextConfiguration;
import org.testcontainers.lifecycle.Startables;
import org.testcontainers.postgresql.PostgreSQLContainer;

import java.util.Map;
import java.util.stream.Stream;

@ContextConfiguration(initializers = AbstractIntegrationTest.Initializer.class)
public class AbstractIntegrationTest {

    // Class Initializer
    static class Initializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

        // Container PostgreSQL que será utilizado durante os testes de integração
        static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:17-alpine");

        // Inicializa o container PostgreSQL
        private static void startContainers() {
            Startables.deepStart(Stream.of(postgres)).join();
        }

        // Cria as configurações de conexão com o PostgreSQL.
        // Os valores são obtidos dinamicamente nesse método, através do Testcontainer quando ele é iniciado.
        private static Map<String, String> createConnectionConfiguration() {
            return Map.of(
                    "spring.datasource.url", postgres.getJdbcUrl(),
                    "spring.datasource.username", postgres.getUsername(),
                    "spring.datasource.password", postgres.getPassword()
            );
        }

        @Override
        public void initialize(ConfigurableApplicationContext applicationContext) {

            // O Environment reúne as fontes de configurações que o Spring pode consultar.
            // É como uma "grande coleção" de configurações.

            // PropertySource é uma fonte de propriedades, e o Environment pode ter várias,
            // formando uma lista de fontes.

            // Inicializa o PostgreSQL para podermos pegar suas informações de conexão.
            startContainers();

            // Pega o Environment do contexto da nossa aplicação/teste.
            ConfigurableEnvironment environment = applicationContext.getEnvironment();

            // Cria uma "fonte" de propriedades usando o Map
            // retornado por createConnectionConfiguration().
            MapPropertySource testcontainers = new MapPropertySource(
                    "testcontainers",
                    (Map) createConnectionConfiguration());

            // Coloca essa fonte de propriedades dentro do Environment como prioridade.
            // addFirst() coloca testcontainers no primeiro lugar da lista de PropertySources.
            environment.getPropertySources().addFirst(testcontainers);
        }
    }
}