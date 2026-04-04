package guru.springframework.config;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * La clase JpaIntegrationTest se anota con @Configuration para indicar que es una clase de configuración de Spring,
 * y con @EnableAutoConfiguration para habilitar la configuración automática de Spring Boot.
 * Esta clase se utiliza para configurar el entorno de pruebas de integración con JPA,
 * permitiendo que Spring Boot configure automáticamente los componentes necesarios para las pruebas.
 */
@Configuration
@EnableAutoConfiguration
@ComponentScan(basePackages = {"guru.springframework"})
public class JpaIntegrationTest {

}
