package br.com.fiap.clyvet;

import org.flywaydb.core.Flyway;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClyvetApplication {

    public static void main(String[] args) {

        System.out.println("🚀 FORÇANDO O FLYWAY ANTES DO SPRING BOOT INICIAR...");

        String dbUrl = System.getenv("DB_URL");
        String dbUsername = System.getenv("DB_USERNAME");
        String dbPassword = System.getenv("DB_PASSWORD");

        if (dbUrl == null || dbUsername == null || dbPassword == null) {
            throw new IllegalStateException(
                    "As variáveis de ambiente DB_URL, DB_USERNAME e DB_PASSWORD precisam estar configuradas."
            );
        }

        Flyway flyway = Flyway.configure()
                .dataSource(dbUrl, dbUsername, dbPassword)
                .locations("classpath:db/migration")
                .baselineOnMigrate(true)
                .load();

        flyway.migrate();

        System.out.println("✅ BANCO DE DADOS PRONTO! LIBERANDO O HIBERNATE...");

        SpringApplication.run(ClyvetApplication.class, args);
    }
}
