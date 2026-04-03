package guru.springframework.services;

import java.util.List;

/**
 * La interfaz CRUDService es una interfaz genérica que define las operaciones básicas CRUD para un tipo de objeto específico.
 * Al utilizar una interfaz genérica, se puede implementar esta interfaz para diferentes tipos de objetos sin necesidad de duplicar el código,
 * lo que promueve la reutilización y la flexibilidad en la aplicación.
 */
public interface CRUDService<T> {
	
	List<?> listAll();
	
	T getById(Integer id);
	
	T saveOrUpdate(T domainObject);
	
	void delete(Integer id);

}
