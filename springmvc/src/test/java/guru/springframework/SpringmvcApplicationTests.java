package guru.springframework;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringmvcApplicationTests {

	// Este test verifica que el contexto de la aplicación se carga correctamente sin lanzar excepciones.
	@Test
	void contextLoads() {
	}
	
	@Test
	void testMainMethod() {
		// Llamando al método main de la clase SpringmvcApplication para asegurarse de que la aplicación se inicia correctamente.
		SpringmvcApplication.main(new String[] {});	
	}

}
