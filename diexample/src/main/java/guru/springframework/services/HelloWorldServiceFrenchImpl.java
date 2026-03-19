package guru.springframework.services;

public class HelloWorldServiceFrenchImpl implements HelloWorldService {

	@Override
	public String getGreeting() {
		System.out.println("[HelloWorldServiceFrenchImpl] - getGreeting() - Obteniendo el saludo en francés...");
		return "Bonjour le Monde!";
	}

}
