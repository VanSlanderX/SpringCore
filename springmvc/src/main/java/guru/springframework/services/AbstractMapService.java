package guru.springframework.services;

import guru.springframework.domain.DomainObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** 
 * La clase abstracta AbstractMapService proporciona una implementación básica de un servicio de gestión de objetos de dominio utilizando un mapa (HashMap) para almacenar los objetos.
 * Esta clase implementa la interfaz CRUDService, lo que significa que proporciona métodos para realizar operaciones CRUD en los objetos de dominio.
 * Define un mapa que se utiliza para almacenar los objetos de dominio, donde la clave es un Integer (el identificador del objeto) y el valor es un DomainObject (el objeto de dominio en sí).
 * El constructor de la clase inicializa el mapa y llama al método loadDomainObjects(), el cual debe ser implementado por las clases concretas que extiendan AbstractMapService para cargar los objetos de dominio específicos.
 */
public abstract class AbstractMapService {

	protected Map<Integer, DomainObject> domainMap;
	
	protected AbstractMapService() {
		domainMap = new HashMap<>();
		loadDomainObjects();
	}
	
	public List<DomainObject> listAll() {
		return new ArrayList<>(domainMap.values());
	}
	
	public DomainObject getById(Integer id) {
		return domainMap.get(id);
	}
	
	public DomainObject saveOrUpdate(DomainObject domainObject) {
		if (domainObject != null) {
			if (domainObject.getId() == null) {
				domainObject.setId(getNextId());
			}
			domainMap.put(domainObject.getId(), domainObject);
			return domainObject;
		} else {
			throw new RuntimeException("Domain object cannot be null");
		}
	}
	
	public void delete(Integer id) {
		domainMap.remove(id);
	}
	
	private Integer getNextId() {
		return Collections.max(domainMap.keySet()) + 1;
	}
	
	protected abstract void loadDomainObjects();
	
}
