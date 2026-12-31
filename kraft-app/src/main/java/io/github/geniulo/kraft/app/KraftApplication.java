package io.github.geniulo.kraft.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "io.github.geniulo.kraft")
public class KraftApplication {
    public static void main(String[] args) {
        SpringApplication.run(KraftApplication.class, args);
    }
}
