package org.test.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class InjectedBySetterService {
	private HelloWorldService helloWorldService;
	
	/** 
	 * Un setter es un método público cualquiera, y podría tener lógica adicional. Por eso, 
	 * Spring requiere la anotación explícita para saber que ese método debe usarse para inyectar un bean.
	 * VENTAJAS:
	 * - Permite cambiar la dependencia después de la creación del objeto.
	 * - Puede ser útil para dependencias opcionales.
	 * DESVENTAJAS:
	 * - El objeto puede estar en un estado inconsistente si se olvida llamar al setter para inyectar la dependencia.
	 * - No favorece la inmutabilidad.
	 */
	@Autowired
	public void setHelloWorldService(HelloWorldService helloWorldService) {
		this.helloWorldService = helloWorldService;
	}
	
	public void retrieveMessage() {
		System.out.println("[InjectedByConstructorService] - retrieveMessage() - Llamando al servicio HelloWorldService...");
		helloWorldService.sayHello();
	}
}
