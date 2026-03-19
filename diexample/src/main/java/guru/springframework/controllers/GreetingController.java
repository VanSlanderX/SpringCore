package guru.springframework.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import guru.springframework.services.HelloWorldService;

/**
 * La anotación @Controller indica que esta clase es un controlador de Spring MVC, lo que significa que 
 * manejará las solicitudes web y devolverá respuestas. En este caso, el GreetingController se encargará 
 * de manejar las solicitudes relacionadas con los saludos.
 */
@Controller
public class GreetingController {

	private HelloWorldService helloWorldService;
	
	/**
	 * Este método es un setter para inyectar la dependencia de HelloWorldService en el GreetingController.
	 * La anotación @Autowired indica a Spring que debe inyectar automáticamente una instancia de HelloWorldService 
	 * cuando se cree el GreetingController. Esto permite que el GreetingController utilice los métodos de 
	 * HelloWorldService sin tener que preocuparse por su creación o gestión, promoviendo así la inversión de control 
	 * y la separación de responsabilidades.
	 */
	@Autowired
	public void setHelloWorldService(HelloWorldService helloWorldService) {
		this.helloWorldService = helloWorldService;
	}
	
	public String sayHello() {
		System.out.println("[GreetingController] - sayHello() - Llamando al método getGreeting() del servicio de saludos...");
		
		String greeting = helloWorldService.getGreeting();
		System.out.println("[GreetingController] - sayHello() - Saludo obtenido del servicio: " + greeting);
		
		return greeting;
	}
	
}