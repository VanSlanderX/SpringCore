package guru.springframework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import guru.springframework.controllers.GreetingController;

/**
 * La anotacion @SpringBootApplication es una anotación de conveniencia que agrega:
 * - @Configuration: Indica que la clase puede contener definiciones de beans.
 * - @EnableAutoConfiguration: Habilita la configuración automática de Spring Boot.
 * - @ComponentScan: Permite a Spring escanear el paquete actual y sus subpaquetes para detectar 
 *   componentes, servicios y otras clases anotadas con @Component, @Service, @Repository, etc.
 * Esto facilita la configuración y el arranque de la aplicación, ya que Spring Boot se encargará de configurar automáticamente los beans y componentes necesarios.
 */
@SpringBootApplication
public class DependencyInjectionApplication {

	public static void main(String[] args) {
		System.out.println("[DependencyInjectionApplication] - main() - Iniciando la aplicación...");
		
		ApplicationContext ctx =  SpringApplication.run(DependencyInjectionApplication.class, args);
		System.out.println("[DependencyInjectionApplication] - main() - Contexto de la aplicación cargado: " + ctx.getDisplayName());
		
		GreetingController greetingController = (GreetingController) ctx.getBean("greetingController");
		System.out.println("\n[DependencyInjectionApplication] - main() - Bean 'greetingController' obtenido: " + greetingController);
		
		System.out.println("[DependencyInjectionApplication] - main() - Llamando al método sayHello() del controlador de saludos...");
		greetingController.sayHello();
	}

}
