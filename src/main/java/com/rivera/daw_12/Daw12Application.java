package com.rivera.daw_12;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableAspectJAutoProxy
@EntityScan("com.rivera.daw_12.entity")
@EnableJpaRepositories("com.rivera.daw_12.repository")
public class Daw12Application {

	public static void main(String[] args) {
		SpringApplication.run(Daw12Application.class, args);
        System.out.println(" SISTEMA SABOR GOURMET INICIADO");
        System.out.println(" URL: http://localhost:8080");
        System.out.println(" Usuario Admin: admin / admin123");
        System.out.println(" Usuario Mozo: mozo1 / mozo123");
	}

}
