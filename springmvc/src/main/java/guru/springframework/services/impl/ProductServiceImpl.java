package guru.springframework.services.impl;

import guru.springframework.domain.DomainObject;
import guru.springframework.domain.Product;
import guru.springframework.services.AbstractMapService;
import guru.springframework.services.ProductService;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

/**
 * La anotacion @Service indica que esta clase es un servicio de Spring, lo que permite a Spring gestionar su ciclo de vida
 * y realizar inyecciones de dependencias si es necesario. En este caso, el servicio se encarga de proporcionar una lista de productos.
 * En el constructor de la clase, se llama al método loadProducts() para cargar una lista de productos predefinidos en un mapa.
 * El método listAll() devuelve una lista de todos los productos almacenados en el mapa, lo que permite a otras partes de la aplicación acceder a esta información.
 * En resumen, esta clase es una implementación simple de un servicio de productos que proporciona una lista de productos predefinidos para su uso en la aplicación.
 */
@Service
@Profile(value = "map")
public class ProductServiceImpl extends AbstractMapService implements ProductService {
	
	@Override
	public List<DomainObject> listAll() {
		return super.listAll();
	}

	@Override
	public Product getById(Integer id) {
		return (Product) super.getById(id);
	}
	
	@Override
	public Product saveOrUpdate(Product product) {
		return (Product) super.saveOrUpdate(product);
	}
	
	@Override
	public void delete(Integer id) {
		super.delete(id);
	}
	
	protected void loadDomainObjects() {
		
		domainMap = new HashMap<>();
		
		Product product1 = new Product();
		product1.setId(1);
		product1.setDescription("Product 1");
		product1.setPrice(new BigDecimal("12.99"));
		product1.setImageUrl("http://example.com/product1.jpg");
		domainMap.put(product1.getId(), product1);
		
		Product product2 = new Product();
		product2.setId(2);
		product2.setDescription("Product 2");
		product2.setPrice(new BigDecimal("14.99"));
		product2.setImageUrl("http://example.com/product2.jpg");
		domainMap.put(product2.getId(), product2);
		
		Product product3 = new Product();
		product3.setId(3);
		product3.setDescription("Product 3");
		product3.setPrice(new BigDecimal("34.99"));
		product3.setImageUrl("http://example.com/product3.jpg");
		domainMap.put(product3.getId(), product3);
		
		Product product4 = new Product();
		product4.setId(4);
		product4.setDescription("Product 4");
		product4.setPrice(new BigDecimal("44.99"));
		product4.setImageUrl("http://example.com/product4.jpg");
		domainMap.put(product4.getId(), product4);
		
		Product product5 = new Product();
		product5.setId(5);
		product5.setDescription("Product 5");
		product5.setPrice(new BigDecimal("54.99"));
		product5.setImageUrl("http://example.com/product5.jpg");
		domainMap.put(product5.getId(), product5);
		
	}
}
