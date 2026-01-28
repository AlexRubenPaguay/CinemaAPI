package com.cine;

import com.cine.Data_Test.Load_Data_Test;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class CineApplication {

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private Load_Data_Test _dataTest;

    @PostConstruct
    public void init() {
        String funcion1 = _dataTest.crearFuncion1();
        jdbcTemplate.execute(funcion1);
        String funcion2 = _dataTest.crearFuncion2();
        jdbcTemplate.execute(funcion2);
    }

    public static void main(String[] args) {
        SpringApplication.run(CineApplication.class, args);
    }

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API CINE - Spring Boot 3")
                        .version("0.1")
                        .description("App Cine Spring Boot 3 con Swagger")
                        .termsOfService("http://swagger.io/terms/")
                        .license(new License().name("Apache 2.0").url("http://springdoc.org")));
    }


}
