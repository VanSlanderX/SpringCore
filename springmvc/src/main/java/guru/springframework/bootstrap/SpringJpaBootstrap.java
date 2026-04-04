package guru.springframework.bootstrap;

import guru.springframework.domain.Product;
import guru.springframework.services.ProductService;
import java.math.BigDecimal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

/** 
 * La clase SpringJpaBootstrap implementa la interfaz ApplicationListener y se anota con @Component para que Spring la detecte como un componente. 
 * Al implementar ApplicationListener<ContextRefreshedEvent>, esta clase se asegura de que el método onApplicationEvent se ejecute cada vez que se refresca el contexto de la aplicación,
 * lo que es útil para cargar datos iniciales o realizar tareas de configuración al iniciar la aplicación.
 * En este caso, el método loadProducts se encarga de crear y guardar varios productos utilizando el servicio ProductService.
 * 
 */
@Component
public class SpringJpaBootstrap implements ApplicationListener<ContextRefreshedEvent> {

	private ProductService productService;
	
	@Autowired
	public void setProductService(ProductService productService) {
		this.productService = productService;
	}
	
	@Override
	public void onApplicationEvent(ContextRefreshedEvent contextRefreshedEvent) {
		loadProducts();
	}

	private void loadProducts() {
		
		Product product1 = new Product();
		product1.setDescription("Product 1");
		product1.setPrice(new BigDecimal("12.99"));
		product1.setImageUrl("http://example.com/product1.jpg");
		productService.saveOrUpdate(product1);
		
		Product product2 = new Product();
		product2.setDescription("Product 2");
		product2.setPrice(new BigDecimal("14.99"));
		product2.setImageUrl("http://example.com/product2.jpg");
		productService.saveOrUpdate(product2);
		
		Product product3 = new Product();
		product3.setDescription("Product 3");
		product3.setPrice(new BigDecimal("34.99"));
		product3.setImageUrl("http://example.com/product3.jpg");
		productService.saveOrUpdate(product3);
		
		Product product4 = new Product();
		product4.setDescription("Product 4");
		product4.setPrice(new BigDecimal("44.99"));
		product4.setImageUrl("http://example.com/product4.jpg");
		productService.saveOrUpdate(product4);
		
		Product product5 = new Product();
		product5.setDescription("Product 5");
		product5.setPrice(new BigDecimal("54.99"));
		product5.setImageUrl("http://example.com/product5.jpg");
		productService.saveOrUpdate(product5);
	}
	
}
