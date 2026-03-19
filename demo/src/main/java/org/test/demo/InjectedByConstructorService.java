package org.test.demo;

import org.springframework.stereotype.Component;

@Component
public class InjectedByConstructorService {
	private HelloWorldService helloWorldService;
	
	/** 
	 * Desde Spring 4.3 @Autowired no es necesario porque Spring detecta automáticamente el constructor con parámetros para la inyección de dependencias
	 * Si hubiera más de un constructor, entonces sí sería necesario usar @Autowired para indicar cuál se debe usar para la inyección
	 * VENTAJAS: 
	 * - Favorece la inmutabilidad. 
	 * - Facilita pruebas unitarias (puedes pasar mocks directamente).
	 * - Evita NullPointerException porque las dependencias se inicializan al crear el objeto.
	 * DESVENTAJAS:
	 * - No permite cambiar la dependencia después de la creación del objeto.
	 * - Puede ser más verboso si hay muchas dependencias, aunque esto también puede ser una señal de que la clase tiene demasiadas responsabilidades.
	 */
	public InjectedByConstructorService(HelloWorldService helloWorldService) {
		this.helloWorldService = helloWorldService;
	}
	
	public void retrieveMessage() {
		System.out.println("[InjectedByConstructorService] - retrieveMessage() - Llamando al servicio HelloWorldService...");
		helloWorldService.sayHello();
	}
}
