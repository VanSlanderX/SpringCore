package guru.springframework.services;

public class HelloWorldServiceGermanImpl implements HelloWorldService {

	@Override
	public String getGreeting() {
		System.out.println("[HelloWorldServiceGermanImpl] - getGreeting() - Obteniendo el saludo en alemán...");
		return "Hallo Welt!";
	}

}
