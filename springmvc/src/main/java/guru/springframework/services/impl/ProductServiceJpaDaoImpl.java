package guru.springframework.services.impl;

import guru.springframework.domain.Product;
import guru.springframework.services.ProductService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;

import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile(value = "jpadao")
public class ProductServiceJpaDaoImpl implements ProductService {

	// EntityManagerFactory es una interfaz de JPA que se utiliza para crear instancias de EntityManager, que a su vez se utilizan para interactuar con la base de datos utilizando JPA.
	private EntityManagerFactory entityManagerFactory;
	
	/**
	 * La anotación @PersistenceUnit se utiliza para inyectar una instancia de EntityManagerFactory en la clase ProductServiceJpaDaoImpl.
	 * Al utilizar @PersistenceUnit, Spring se encargará de proporcionar automáticamente una instancia de EntityManagerFactory configurada
	 * según las propiedades definidas en el archivo de configuración de JPA.
	 */
	@PersistenceUnit
	public void setEmFactory(EntityManagerFactory entityManagerFactory) {
		this.entityManagerFactory = entityManagerFactory;
	}
	
	@Override
	public List<Product> listAll() {
		try (EntityManager entityManager = entityManagerFactory.createEntityManager()) { 
			return entityManager.createQuery("from Product", Product.class).getResultList();
		}
	}

	@Override
	public Product getById(Integer id) {
		try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
			return entityManager.find(Product.class, id);
		}
	}

	@Override
	public Product saveOrUpdate(Product domainObject) {
		try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
			entityManager.getTransaction().begin();
			Product savedProduct = entityManager.merge(domainObject);
			entityManager.getTransaction().commit();
		
			return savedProduct;
		}
	}

	@Override
	public void delete(Integer id) {
		try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {
			entityManager.getTransaction().begin();
			entityManager.remove(entityManager.find(Product.class, id));
			entityManager.getTransaction().commit();
		}
	}

}
