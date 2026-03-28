package guru.springframework.controllers;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

public class IndexControllerTest {

	private MockMvc mockMvc;
	private IndexController indexController;
	
	/** El método setUp() se ejecuta antes de cada prueba y se encarga de configurar el entorno de prueba. 
	 * En este caso, se crea una instancia del controlador IndexController y se configura MockMvc para simular las solicitudes HTTP al controlador. 
	 * Esto permite realizar pruebas unitarias en el controlador sin necesidad de iniciar un servidor web completo, lo que hace que las pruebas sean más rápidas y eficientes. 
	 */
	@BeforeEach
	public void setUp() {
		indexController = new IndexController();
		mockMvc = MockMvcBuilders.standaloneSetup(indexController).build();
	}
	
	/** El método testMockMVC() es una prueba unitaria que verifica el comportamiento del controlador IndexController.
	 * En esta prueba, se simula una solicitud HTTP GET a la raíz del sitio ("/") y se espera que el controlador responda con un estado HTTP 200 (OK) y que la vista devuelta sea "index".
	 * Esto se logra utilizando el objeto MockMvc para realizar la solicitud y luego utilizando las expectativas para verificar el resultado.
	 */
	@Test
	public void testMockMVC() throws Exception {
		mockMvc.perform(get("/"))
			.andExpect(status().isOk())
			.andExpect(view().name("index"));
	}
}
