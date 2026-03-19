package guru.springframework.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Esta clase es una implementación de HelloWorldService que proporciona un saludo en español.
 * La anotación @Profile("spanish") indica que este bean solo se cargará en el contexto de Spring 
 * cuando el perfil "spanish" esté activo. Esto permite tener diferentes implementaciones de 
 * HelloWorldService para diferentes perfiles (por ejemplo, "english", "french", etc.) y seleccionar 
 * cuál usar en tiempo de ejecución según el perfil activo.
 */
@Profile("spanish")		// Este bean se cargará solo si el perfil activo es "spanish".
@Component
public class HelloWorldSpanishServiceImpl implements HelloWorldService {

	@Override
	public String getGreeting() {
		System.out.println("[HelloWorldSpanishServiceImpl] - getGreeting() - Obteniendo el saludo en español...");
		return "¡Hola Mundo!";
	}

}
