package guru.springframework.config;

import guru.springframework.services.HelloWorldFactory;
import guru.springframework.services.HelloWorldService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/** 
 * La anotacion @Configuration se utiliza para indicar que esta clase es una clase de configuración de Spring.
 * Las clases anotadas con @Configuration pueden contener definiciones de beans y otras configuraciones relacionadas con el contexto de la aplicación.
 * En este caso, HelloConfig define dos beans: helloWorldEnglishService y helloWorldSpanishService, que son instancias de HelloWorldEnglishServiceImpl y HelloWorldSpanishServiceImpl.
 * Esto permite que estos servicios de saludos estén disponibles para ser inyectados en otras partes de la aplicación, como controladores o servicios que dependan de ellos.
 */
@Configuration
public class HelloConfig {
	
	/** 
	 * La anotacion @Bean se utiliza para indicar que el método helloWorldEnglishService() devuelve un bean que debe ser gestionado por el contenedor de Spring.
	 * El nombre del bean será "helloWorldEnglishService" (el nombre del método) y su tipo será HelloWorldEnglishServiceImpl.
	 * Cada vez que se solicite un bean de este tipo, Spring llamará a este método para crear una nueva instancia del servicio de saludos en inglés.
	 */
	@Bean
	HelloWorldFactory helloWorldFactory() {
		System.out.println("[HelloConfig] - helloWorldFactory() - Creando el bean HelloWorldFactory");
		return new HelloWorldFactory();
	}
	
	@Bean
	@Profile("english")
	HelloWorldService helloWorldServiceEnglish(HelloWorldFactory factory) {
		System.out.println("[HelloConfig] - helloWorldServiceEnglish() - Creando el bean HelloWorldServiceEnglishImpl");
		return factory.createHelloWorldService("en");
	}
	
	@Bean
	@Profile("french")
	HelloWorldService helloWorldServiceFrench(HelloWorldFactory factory) {
		System.out.println("[HelloConfig] - helloWorldServiceFrench() - Creando el bean HelloWorldServiceFrenchImpl");
		return factory.createHelloWorldService("fr");
	}
	
	@Bean
	@Profile("german")
	HelloWorldService helloWorldServiceGerman(HelloWorldFactory factory) {
		System.out.println("[HelloConfig] - helloWorldServiceGerman() - Creando el bean HelloWorldServiceGermanImpl");
		return factory.createHelloWorldService("ge");
	}
	
	@Bean
	@Profile("spanish")
	HelloWorldService helloWorldServiceSpanish(HelloWorldFactory factory) {
		System.out.println("[HelloConfig] - helloWorldServiceSpanish() - Creando el bean HelloWorldServiceSpanishImpl");
		return factory.createHelloWorldService("sp");
	}
}
