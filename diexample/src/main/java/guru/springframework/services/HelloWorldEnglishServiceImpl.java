package guru.springframework.services;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Esta clase es una implementación de HelloWorldService que proporciona un saludo en inglés.
 * La anotación @Profile("english") indica que este bean solo se cargará en el contexto de Spring 
 * cuando el perfil "english" esté activo. Esto permite tener diferentes implementaciones de 
 * HelloWorldService para diferentes perfiles (por ejemplo, "spanish", "french", etc.) y seleccionar 
 * cuál usar en tiempo de ejecución según el perfil activo.
 */
@Profile({"english", "default"}) 	// Este bean se cargará si el perfil es "english" o si no se ha especificado ningún perfil (default).
@Component
public class HelloWorldEnglishServiceImpl implements HelloWorldService {

	@Override
	public String getGreeting() {
		System.out.println("[HelloWorldEnglishServiceImpl] - getGreeting() - Obteniendo el saludo en inglés...");
		return "Hello World!";
	}

}
