package guru.springframework.services;

public class HelloWorldServiceEnglishImpl implements HelloWorldService {

	@Override
	public String getGreeting() {
		System.out.println("[HelloWorldServiceEnglishImpl] - getGreeting() - Obteniendo el saludo en inglés...");
		return "Hello World!";
	}

}
