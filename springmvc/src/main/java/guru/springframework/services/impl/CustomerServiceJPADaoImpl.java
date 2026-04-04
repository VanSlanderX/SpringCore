package guru.springframework.services.impl;

import guru.springframework.domain.Customer;
import guru.springframework.services.CustomerService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;
import java.util.List;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("jpadao")
public class CustomerServiceJPADaoImpl implements CustomerService {

	private EntityManagerFactory emf;

    @PersistenceUnit
    public void setEmf(EntityManagerFactory emf) {
        this.emf = emf;
    }

    @Override
    public List<Customer> listAll() {
    	try (EntityManager em = emf.createEntityManager()) {
    		return em.createQuery("from Customer", Customer.class).getResultList();
    	}
    }

    @Override
    public Customer getById(Integer id) {
    	try (EntityManager em = emf.createEntityManager()) {
    		return em.find(Customer.class, id);
    	}
    }

    @Override
    public Customer saveOrUpdate(Customer domainObject) {
    	try (EntityManager em = emf.createEntityManager()) {
    		em.getTransaction().begin();
    		Customer savedCustomer = em.merge(domainObject);
    		em.getTransaction().commit();

    		return savedCustomer;
    	}
    }

    @Override
    public void delete(Integer id) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.remove(em.find(Customer.class, id));
            em.getTransaction().commit();
        }
    }
}
