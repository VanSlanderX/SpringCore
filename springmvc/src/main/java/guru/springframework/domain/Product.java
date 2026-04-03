package guru.springframework.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import java.math.BigDecimal;

/**
 * La anotacion @Entity indica que esta clase es una entidad de JPA, lo que significa que se mapeará a una tabla en la base de datos. 
* Cada instancia de esta clase representará una fila en la tabla correspondiente. JPA se encargará de gestionar la persistencia de los objetos de esta clase, 
* permitiendo realizar operaciones como guardar, actualizar, eliminar y consultar datos en la base de datos de manera sencilla.
*/ 
@Entity
public class Product implements DomainObject { 

	/**
	 * La anotacion @Id indica que el campo id es la clave primaria de la entidad. Esto significa que cada instancia de Product tendrá un valor único en este campo,
	 * que se utilizará para identificar de manera única cada registro en la tabla de la base de datos.
	 * 
	 * La anotacion @GeneratedValue con strategy = GenerationType.AUTO indica que el valor del campo id se generará automáticamente 
	 * por el proveedor de persistencia (como Hibernate) cuando se inserte un nuevo registro en la base de datos.
	 * Esto facilita la gestión de las claves primarias, ya que no es necesario asignar manualmente un valor único para cada nuevo producto.
	 */ 
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO) 
	private Integer id;
	
	/**
	 * La anotacion @Version se utiliza para implementar el control de concurrencia optimista en JPA. 
	 * Esto significa que cada vez que se actualice una entidad, el valor del campo version se incrementará automáticamente. 
	 * Si dos transacciones intentan actualizar la misma entidad al mismo tiempo, JPA verificará el valor de version para asegurarse de que no haya conflictos. 
	 * Si el valor de version ha cambiado desde que se cargó la entidad, JPA lanzará una excepción OptimisticLockException, lo que permite manejar adecuadamente los conflictos de concurrencia.
	 */ 
	@Version
	private Integer version; 
	
	private String description;
	private BigDecimal price;
	private String imageUrl;
	
	public Integer getId() {
		return id;
	}
	
	public void setId(Integer id) {
		this.id = id;
	}
	
	public Integer getVersion() {
		return version;
	}
	
	public void setVersion(Integer version) {
		this.version = version;
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public BigDecimal getPrice() {
		return price;
	}
	
	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	
	public String getImageUrl() {
		return imageUrl;
	}
	
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	
}
