package org.test.demo;

import org.springframework.stereotype.Component;

/**
 * La anotacion @Component indica que esta clase es un componente de Spring,
 * lo que permite que Spring la detecte y la gestione como un bean dentro del contexto de la aplicación.
 * Al marcar esta clase con @Component, Spring la escaneará automáticamente durante el proceso de inicialización
 * y la registrará como un bean que puede ser inyectado en otras partes de la aplicación, como se muestra en DemoApplication.java.
 */
@Component
public class HelloWorld {
	void sayHello() {
		System.out.println("[HelloWorld] - sayHello() - ***** Hello World! *****");
	}
}
