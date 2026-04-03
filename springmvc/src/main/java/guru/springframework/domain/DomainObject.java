package guru.springframework.domain;

/**
 * La interface DomainObject es una interfaz que define un contrato para los objetos de dominio en la aplicación.
 * Esta interfaz establece que cualquier clase que implemente DomainObject debe tener un método getId() para obtener el identificador único del objeto y un método setId(Integer id) para establecer dicho identificador.
 * El propósito de esta interfaz es proporcionar una estructura común para los objetos de dominio, lo que facilita la gestión y manipulación de estos objetos en la aplicación.
 * Al implementar esta interfaz, las clases de dominio pueden ser tratadas de manera uniforme, lo que simplifica el código y mejora la mantenibilidad. 
 */
public interface DomainObject {

	Integer getId();
	void setId(Integer id);
}
