package guru.springframework.services;

import guru.springframework.config.JpaIntegrationTest;
import guru.springframework.domain.Product;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * La anotacion @SpringBootTest se utiliza para indicar que la clase de prueba es una prueba de integración que requiere el contexto completo de Spring Boot.
 * Esto significa que se cargarán todos los beans y configuraciones de la aplicación, lo que permite realizar pruebas más completas y realistas.
 * En este caso, se especifica que la clase de prueba debe usar la configuración definida en JpaIntegrationTest.class,
 * lo que sugiere que esta clase contiene configuraciones específicas para pruebas de integración con JPA (Java Persistence API).
 * La anotacion@SpringBootTest incluye a la anotacion @ExtendWith(SpringExtension.class) de forma predeterminada, lo que permite la integración con el marco de pruebas de JUnit 5.
 */
@SpringBootTest(classes = {JpaIntegrationTest.class})
@ActiveProfiles("jpadao")
public class ProductServiceJpaDaoImplTest {

	private ProductService productService;
	
	@Autowired
	public void setProductService(ProductService productService) {
		this.productService = productService;
	}
	
	@Test
	void testListMethod() throws Exception {
		List<Product> products = (List<Product>) productService.listAll();
		assert products.size() == 5;
	}
}
