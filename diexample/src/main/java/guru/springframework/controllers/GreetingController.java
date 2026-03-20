package guru.springframework.controllers;

import guru.springframework.services.HelloWorldService;

public class GreetingController {

	private HelloWorldService helloWorldService;
	
	private HelloWorldService helloWorldServiceSpanish;
	
	public void setHelloWorldService(HelloWorldService helloWorldService) {
		this.helloWorldService = helloWorldService;
	}
	
	public void setHelloWorldServiceSpanish(HelloWorldService helloWorldServiceSpanish) {
		this.helloWorldServiceSpanish = helloWorldServiceSpanish;
	}
	
	public String sayHello() {
		System.out.println("[GreetingController] - sayHello() - Llamando al método getGreeting() del servicio de saludos...");
		
		String greeting = helloWorldService.getGreeting();
		System.out.println("[GreetingController] - sayHello() - Saludo obtenido del servicio: " + greeting);
		
		System.out.println("[GreetingController] - sayHello() - Llamando al método getGreeting() del servicio de saludos en español...");
		System.out.println("[GreetingController] - sayHello() - Saludo obtenido del servicio: " + helloWorldServiceSpanish.getGreeting());
		
		return greeting;
	}
	
}