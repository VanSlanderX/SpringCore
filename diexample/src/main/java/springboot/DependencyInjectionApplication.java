package springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import guru.springframework.controllers.GreetingController;

/**
 * La anotacion @ComponentScan se utiliza para especificar los paquetes que Spring debe escanear para encontrar componentes, servicios y controladores.
 * En este caso, Spring escanea los paquetes "guru.springframework.controllers" y "guru.springframework.services" para detectar
 * las clases anotadas con @Controller, @Service, @Component, etc.
 */
@ComponentScan(basePackages = {"guru.springframework.controllers", "guru.springframework.services"})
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
