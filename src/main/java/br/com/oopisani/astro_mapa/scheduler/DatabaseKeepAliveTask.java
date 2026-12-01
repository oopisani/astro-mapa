package br.com.oopisani.astro_mapa.scheduler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;


// Rotina agendada para manter o banco de dados ativo (Aiven/PostgreSQL),
// evitando a suspensão por ociosidade. Requer @EnableScheduling
// na classe principal.

@Component
public class DatabaseKeepAliveTask {

    private static final Logger log = LoggerFactory.getLogger(DatabaseKeepAliveTask.class);

    private final JdbcTemplate jdbcTemplate;

    public DatabaseKeepAliveTask(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Scheduled(fixedRateString = "${keepalive.rate-ms:3600000}")
    public void keepDatabaseAlive() {
        writePing();
        readRealTable();
    }

    private void writePing() {
        try {
            Timestamp lastPing = jdbcTemplate.queryForObject("""
                    INSERT INTO keep_alive (id, last_ping) VALUES (1, NOW())
                    ON CONFLICT (id) DO UPDATE SET last_ping = NOW()
                    RETURNING last_ping
                    """, Timestamp.class);
            log.info("Keep-alive (escrita) executado: {}", lastPing);
        } catch (Exception e) {
            log.error("Falha na escrita do keep-alive", e);
        }
    }

    private void readRealTable() {
        try {
            Long total = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM pins", Long.class);
            log.info("Keep-alive (leitura) executado: {} registros", total);
        } catch (Exception e) {
            log.error("Falha na leitura do keep-alive", e);
        }
    }
}