package guru.springframework.services;

public class HelloWorldServiceSpanishImpl implements HelloWorldService {

	@Override
	public String getGreeting() {
		System.out.println("[HelloWorldServiceSpanishImpl] - getGreeting() - Obteniendo el saludo en español...");
		return "¡Hola Mundo!";
	}

}
