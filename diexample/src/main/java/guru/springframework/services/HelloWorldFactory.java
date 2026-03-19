package guru.springframework.services;

public class HelloWorldFactory {

	public HelloWorldService createHelloWorldService(String language) {
		System.out.println("[HelloWorldFactory] - createHelloWorldService() - Creando el servicio de saludos para el idioma: " + language);
		
		HelloWorldService service = null;
		
		switch (language) {
			case "en":
				service = new HelloWorldServiceEnglishImpl();
				break;
			case "sp":
				service = new HelloWorldServiceSpanishImpl();
				break;
			case "fr":
				service = new HelloWorldServiceFrenchImpl();
				break;
			case "ge":
				service = new HelloWorldServiceGermanImpl();
				break;
			default:
				service = new HelloWorldServiceEnglishImpl();
		}
		
		System.out.println("[HelloWorldFactory] - createHelloWorldService() - Servicio de saludos creado: " + service.getClass().getSimpleName());
		return service;
	}
}
