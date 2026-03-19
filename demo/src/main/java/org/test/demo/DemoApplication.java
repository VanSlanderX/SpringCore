package org.test.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

/**
 * La anotación @SpringBootApplication es una anotación de conveniencia que agrega automáticamente
 * @Configuration, @EnableAutoConfiguration y @ComponentScan. Esto permite que Spring Boot configure
 * automáticamente la aplicación y escanee los componentes en el paquete actual y sus subpaquetes.
 * En este caso, al usar @SpringBootApplication en la clase DemoApplication, Spring Boot escaneará el paquete org.test.demo
 * y encontrará la clase HelloWorld anotada con @Component, registrándola como un bean en el contexto de la aplicación. 
 * Esto permite que podamos obtener una instancia de HelloWorld y llamar a su método sayHello() para imprimir el mensaje "Hello World!" en la consola.
 */
@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		
		System.out.println("[DemoApplication] - main() - Iniciando la aplicación...");
		
		ApplicationContext ctx =  SpringApplication.run(DemoApplication.class, args);
		System.out.println("[DemoApplication] - main() - Contexto de la aplicación cargado: " + ctx.getDisplayName());
		
		InjectedByConstructorService injectedByConstructorService = (InjectedByConstructorService) ctx.getBean("injectedByConstructorService");
		System.out.println("\n[DemoApplication] - main() - Bean 'injectedByConstructorService' obtenido: " + injectedByConstructorService);
		
		System.out.println("[DemoApplication] - main() - Llamando al método retrieveMessage() del servicio inyectado por constructor...");
		injectedByConstructorService.retrieveMessage();
		
		InjectedBySetterService injectedBySetterService = (InjectedBySetterService) ctx.getBean("injectedBySetterService");
		System.out.println("\n[DemoApplication] - main() - Bean 'injectedBySetterService ' obtenido: " + injectedBySetterService);
		
		System.out.println("[DemoApplication] - main() - Llamando al método retrieveMessage() del servicio inyectado por setter...");
		injectedBySetterService.retrieveMessage();
		
	}

}
