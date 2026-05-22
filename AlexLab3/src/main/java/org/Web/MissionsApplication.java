package org.Web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan("org.Entity")
@EnableJpaRepositories("org.Web")
public class MissionsApplication {
    public static void main(String[] args) {
        SpringApplication.run(MissionsApplication.class, args);
    }
}