package guru.springframework.services;

public class HelloWorldEnglishServiceImpl implements HelloWorldService {

	@Override
	public String getGreeting() {
		System.out.println("[HelloWorldEnglishServiceImpl] - getGreeting() - Obteniendo el saludo en inglés...");
		return "Hello World!";
	}

}
