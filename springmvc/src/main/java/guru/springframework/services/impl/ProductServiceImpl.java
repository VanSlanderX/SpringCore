package guru.springframework.services.impl;

import guru.springframework.domain.Product;
import guru.springframework.services.ProductService;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

/**
 * La anotacion @Service indica que esta clase es un servicio de Spring, lo que permite a Spring gestionar su ciclo de vida
 * y realizar inyecciones de dependencias si es necesario. En este caso, el servicio se encarga de proporcionar una lista de productos.
 * En el constructor de la clase, se llama al método loadProducts() para cargar una lista de productos predefinidos en un mapa.
 * El método listAll() devuelve una lista de todos los productos almacenados en el mapa, lo que permite a otras partes de la aplicación acceder a esta información.
 * En resumen, esta clase es una implementación simple de un servicio de productos que proporciona una lista de productos predefinidos para su uso en la aplicación.
 */
@Service
public class ProductServiceImpl implements ProductService {
	
	private Map<Integer, Product> products;
	
	public ProductServiceImpl() {
		loadProducts();
	}
	
	@Override
	public List<Product> listAll() {
		return new ArrayList<>(products.values());
	}
	
	private void loadProducts() {
		products = new HashMap<>();
		
		Product product1 = new Product();
		product1.setId(1);
		product1.setDescription("Product 1");
		product1.setPrice(new BigDecimal("12.99"));
		product1.setImageUrl("http://example.com/product1.jpg");
		products.put(product1.getId(), product1);
		
		Product product2 = new Product();
		product2.setId(2);
		product2.setDescription("Product 2");
		product2.setPrice(new BigDecimal("14.99"));
		product2.setImageUrl("http://example.com/product2.jpg");
		products.put(product2.getId(), product2);
		
		Product product3 = new Product();
		product3.setId(3);
		product3.setDescription("Product 3");
		product3.setPrice(new BigDecimal("34.99"));
		product3.setImageUrl("http://example.com/product3.jpg");
		products.put(product3.getId(), product3);
		
		Product product4 = new Product();
		product4.setId(4);
		product4.setDescription("Product 4");
		product4.setPrice(new BigDecimal("44.99"));
		product4.setImageUrl("http://example.com/product4.jpg");
		products.put(product4.getId(), product4);
		
		Product product5 = new Product();
		product5.setId(5);
		product5.setDescription("Product 5");
		product5.setPrice(new BigDecimal("54.99"));
		product5.setImageUrl("http://example.com/product5.jpg");
		products.put(product5.getId(), product5);
		
	}

	@Override
	public Product getProductById(Integer id) {
		return products.get(id);
	}
	
	@Override
	public Product saveOrUpdateProduct(Product product) {
		if (product != null) {
			if (product.getId() == null) {
				product.setId(getNextId());
			}
			products.put(product.getId(), product);
			return product;
		} else {
			throw new RuntimeException("Product cannot be null");
		}
	}
	
	private Integer getNextId() {
		return Collections.max(products.keySet()) + 1;
	}

	@Override
	public void deleteProduct(Integer id) {
		products.remove(id);
	}
	
}
