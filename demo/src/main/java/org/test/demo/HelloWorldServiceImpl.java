package org.test.demo;

import org.springframework.stereotype.Component;

/**
 * La anotacion @Component indica a Spring que esta clase es un componente y debe ser gestionada como un bean dentro del contexto de la aplicación.
 * Al usar @Component, Spring detectará esta clase durante el escaneo de componentes y la registrará automáticamente como un bean,
 * lo que permite que otras partes de la aplicación puedan inyectarla y utilizarla.
 * El valor "myHelloWorldBean" especificado en la anotación @Component es el nombre del bean que se registrará en el contexto de Spring.
 *  Esto significa que este bean se podrá referenciar por ese nombre específico cuando se necesite inyectarlo en otras partes de la aplicación.
 */

@Component(value = "myHelloWorldBean")
public class HelloWorldServiceImpl implements HelloWorldService {

	public void sayHello() {
		System.out.println("[HelloWorldServiceImpl] - sayHello() - ***** ¡Hola, mundo! *****");
	}
}
