package springboot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
//import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.ImportResource;

import guru.springframework.controllers.GreetingController;

/**
 * La anotación @ImportResource se utiliza para importar un archivo de configuración XML en una aplicación Spring Boot.
 * Esto permite que la aplicación cargue los beans definidos en el archivo XML y los integre con el contexto de Spring Boot.
 * En este caso, se está importando el archivo "spring-config.xml" que se encuentra en el classpath de la aplicación. 
 * Esto es útil para aprovechar configuraciones existentes o para definir beans de una manera más tradicional utilizando XML.
 */
@ImportResource("classpath:/spring/spring-config.xml")
//@ComponentScan(basePackages = {"guru.springframework"})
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
