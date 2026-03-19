package guru.springframework.services;

public class HelloWorldSpanishServiceImpl implements HelloWorldService {

	@Override
	public String getGreeting() {
		System.out.println("[HelloWorldSpanishServiceImpl] - getGreeting() - Obteniendo el saludo en español...");
		return "¡Hola Mundo!";
	}

}
