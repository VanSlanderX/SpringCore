package guru.springframework.controllers;

import static org.hamcrest.CoreMatchers.instanceOf;
import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;

import guru.springframework.domain.Product;
import guru.springframework.services.ProductService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

public class ProductControllerTest {

	/** La anotación @Mock se utiliza para crear un objeto simulado (mock) de la clase ProductService,
	 *  lo que permite realizar pruebas unitarias sin depender de la implementación real del servicio. 
	 *  Esto es útil para aislar el controlador y probar su comportamiento sin tener que preocuparse por la lógica interna del servicio.  
	 */
	@Mock
	private ProductService productService;
	
	/** La anotación @InjectMocks se utiliza para crear una instancia de la clase ProductController e inyectar automáticamente los mocks en ella. 
	 *  Esto permite que el controlador utilice el objeto simulado de ProductService durante las pruebas,
	 *  lo que facilita la verificación del comportamiento del controlador sin depender de la implementación real del servicio. 
	 */
	@InjectMocks
	private ProductController productController;
	
	private MockMvc mockMvc;
	
	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);		// Inicializa los mocks y las inyecciones de dependencias
		mockMvc = MockMvcBuilders.standaloneSetup(productController).build();	// Configura MockMvc para probar el controlador
	}
	
	@Test
	public void testList() throws Exception {
		
		List<Product> products = new ArrayList<>();
		products.add(new Product());
		products.add(new Product());
		
		when(productService.listAll()).thenReturn(products);	// Configura el comportamiento del mock para devolver una lista de productos
		
		mockMvc.perform(get("/products"))		// Realiza una solicitud GET a la URL "/products"
			.andExpect(status().isOk())			// Verifica que el estado de la respuesta sea 200 OK
			.andExpect(view().name("productlist"))		// Verifica que se renderice la vista "products"
			.andExpect(model().attribute("products", hasSize(2)));		// Verifica que el modelo contenga un atributo "products" con una lista de tamaño 2	
	}
	
	@Test
	public void testShow() throws Exception {
		
		Integer id = 1;
		
		// Configura el comportamiento del mock para devolver un producto específico cuando se llame al método getById con el ID 1
		when(productService.getProductById(id)).thenReturn(new Product());
		
		mockMvc.perform(get("/product/1"))		// Realiza una solicitud GET a la URL "/product/1"
			.andExpect(status().isOk())			// Verifica que el estado de la respuesta sea 200 OK
			.andExpect(view().name("product"))		// Verifica que se renderice la vista "product"
			.andExpect(model().attribute("product", instanceOf(Product.class)));		// Verifica que el modelo contenga un atributo "product" con el producto esperado
	}
	
	@Test
	public void testNewProduct() throws Exception {
		
		mockMvc.perform(get("/product/new"))		// Realiza una solicitud GET a la URL "/product/new"
			.andExpect(status().isOk())				// Verifica que el estado de la respuesta sea 200 OK
			.andExpect(view().name("productform"))	// Verifica que se renderice la vista "productform"
			.andExpect(model().attribute("product", instanceOf(Product.class)));		// Verifica que el modelo contenga un atributo "product" con un nuevo producto vacío
	}
	
	@Test
    public void testSaveOrUpdate() throws Exception {
		
        Integer id = 1;
        String description = "Test Description";
        BigDecimal price = new BigDecimal("12.00");
        String imageUrl = "example.com";

        Product returnProduct = new Product();
        returnProduct.setId(id);
        returnProduct.setDescription(description);
        returnProduct.setPrice(price);
        returnProduct.setImageUrl(imageUrl);

        when(productService.saveOrUpdateProduct(any(Product.class))).thenReturn(returnProduct);

        mockMvc.perform(post("/product")
        		.param("id", "1")
        		.param("description", description)
        		.param("price", "12.00")
        		.param("imageUrl", "example.com"))
        .andExpect(status().is3xxRedirection())
        .andExpect(view().name("redirect:/product/1"));

        //verify properties of bound object
        ArgumentCaptor<Product> boundProduct = ArgumentCaptor.forClass(Product.class);
        verify(productService).saveOrUpdateProduct(boundProduct.capture());

        assertEquals(id, boundProduct.getValue().getId());
        assertEquals(description, boundProduct.getValue().getDescription());
        assertEquals(price, boundProduct.getValue().getPrice());
        assertEquals(imageUrl, boundProduct.getValue().getImageUrl());
    }
	
	@Test
	public void testEdit() throws Exception {
		
		Integer id = 1;
		
		// Configura el comportamiento del mock para devolver un producto específico cuando se llame al método getById con el ID 1
		when(productService.getProductById(id)).thenReturn(new Product());
		
		mockMvc.perform(get("/product/edit/1"))		// Realiza una solicitud GET a la URL "/product/edit/1"
			.andExpect(status().isOk())				// Verifica que el estado de la respuesta sea 200 OK
			.andExpect(view().name("productform"))	// Verifica que se renderice la vista "productform"
			.andExpect(model().attribute("product", instanceOf(Product.class)));		// Verifica que el modelo contenga un atributo "product" con el producto esperado para editar
	}
	
	@Test
	public void testDelete() throws Exception {
		
		Integer id = 1;
		
		mockMvc.perform(get("/product/delete/1"))		// Realiza una solicitud GET a la URL "/product/delete/1"
			.andExpect(status().is3xxRedirection())	// Verifica que la respuesta sea una redirección (código de estado 3xx)
			.andExpect(view().name("redirect:/products"));	// Verifica que se redirija a la URL "/products" después de eliminar el producto
		
		verify(productService).deleteProduct(id);		// Verifica que el método deleteProduct del servicio haya sido llamado con el ID correcto
	}
	
}
