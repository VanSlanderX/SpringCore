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

import guru.springframework.domain.Customer;
import guru.springframework.services.CustomerService;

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

class CustomerControllerTest {

	@Mock
	private CustomerService customerService;
	
	@InjectMocks
	private CustomerController customerController;
	
	private MockMvc mockMvc;
	
	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);		// Inicializa los mocks y las inyecciones de dependencias
		mockMvc = MockMvcBuilders.standaloneSetup(customerController).build();	// Configura MockMvc para probar el controlador
	}
	
	@Test
	void testList() throws Exception {
		
		List<Customer> Customers = new ArrayList<>();
		Customers.add(new Customer());
		Customers.add(new Customer());
		
		when(customerService.listAll()).thenReturn((List) Customers);	// Configura el comportamiento del mock para devolver una lista de Customeros
		
		mockMvc.perform(get("/Customers"))		// Realiza una solicitud GET a la URL "/Customers"
			.andExpect(status().isOk())			// Verifica que el estado de la respuesta sea 200 OK
			.andExpect(view().name("Customerlist"))		// Verifica que se renderice la vista "Customers"
			.andExpect(model().attribute("Customers", hasSize(2)));		// Verifica que el modelo contenga un atributo "Customers" con una lista de tamaño 2	
	}
	
	@Test
	void testShow() throws Exception {
		
		Integer id = 1;
		
		// Configura el comportamiento del mock para devolver un Customero específico cuando se llame al método getById con el ID 1
		when(customerService.getById(id)).thenReturn(new Customer());
		
		mockMvc.perform(get("/Customer/1"))		// Realiza una solicitud GET a la URL "/Customer/1"
			.andExpect(status().isOk())			// Verifica que el estado de la respuesta sea 200 OK
			.andExpect(view().name("Customer"))		// Verifica que se renderice la vista "Customer"
			.andExpect(model().attribute("Customer", instanceOf(Customer.class)));		// Verifica que el modelo contenga un atributo "Customer" con el Customero esperado
	}
	
	@Test
	void testNewCustomer() throws Exception {
		
		mockMvc.perform(get("/Customer/new"))		// Realiza una solicitud GET a la URL "/Customer/new"
			.andExpect(status().isOk())				// Verifica que el estado de la respuesta sea 200 OK
			.andExpect(view().name("Customerform"))	// Verifica que se renderice la vista "Customerform"
			.andExpect(model().attribute("Customer", instanceOf(Customer.class)));		// Verifica que el modelo contenga un atributo "Customer" con un nuevo Customero vacío
	}
	
	@Test
    void testSaveOrUpdate() throws Exception {
		
        Integer id = 1;
        Customer returnCustomer = new Customer();
        String firstName = "Micheal";
        String lastName = "Weston";
        String addressLine1 = "1 Main St";
        String addressLine2 = "Apt 301";
        String city = "Miami";
        String state = "Florida";
        String zipCode = "33101";
        String email = "micheal@burnnotice.com";
        String phoneNumber = "305.333.0101";

        returnCustomer.setId(id);
        returnCustomer.setFirstName(firstName);
        returnCustomer.setLastName(lastName);
        returnCustomer.setAddressLine1(addressLine1);
        returnCustomer.setAddressLine2(addressLine2);
        returnCustomer.setCity(city);
        returnCustomer.setState(state);
        returnCustomer.setZipCode(zipCode);
        returnCustomer.setEmail(email);
        returnCustomer.setPhoneNumber(phoneNumber);

        when(customerService.saveOrUpdate(any(Customer.class))).thenReturn(returnCustomer);

        mockMvc.perform(post("/customer")
        		.param("id", "1")
        		.param("firstName", firstName)
        		.param("lastName", lastName)
        		.param("addressLine1", addressLine1)
        		.param("addressLine2", addressLine2)
        		.param("city", city)
        		.param("state", state)
        		.param("zipCode", zipCode)
        		.param("email", email)
        		.param("phoneNumber", phoneNumber))
        .andExpect(status().is3xxRedirection())
        .andExpect(view().name("redirect:customer/show/1"));
        
        ArgumentCaptor<Customer> customerCaptor = ArgumentCaptor.forClass(Customer.class);
        verify(customerService).saveOrUpdate(customerCaptor.capture());

        Customer boundCustomer = customerCaptor.getValue();

        assertEquals(id, boundCustomer.getId());
        assertEquals(firstName, boundCustomer.getFirstName());
        assertEquals(lastName, boundCustomer.getLastName());
        assertEquals(addressLine1, boundCustomer.getAddressLine1());
        assertEquals(addressLine2, boundCustomer.getAddressLine2());
        assertEquals(city, boundCustomer.getCity());
        assertEquals(state, boundCustomer.getState());
        assertEquals(zipCode, boundCustomer.getZipCode());
        assertEquals(email, boundCustomer.getEmail());
        assertEquals(phoneNumber, boundCustomer.getPhoneNumber());


    }
	
	@Test
	void testEdit() throws Exception {
		
		Integer id = 1;
		
		// Configura el comportamiento del mock para devolver un Customero específico cuando se llame al método getById con el ID 1
		when(customerService.getById(id)).thenReturn(new Customer());
		
		mockMvc.perform(get("/Customer/edit/1"))		// Realiza una solicitud GET a la URL "/Customer/edit/1"
			.andExpect(status().isOk())				// Verifica que el estado de la respuesta sea 200 OK
			.andExpect(view().name("Customerform"))	// Verifica que se renderice la vista "Customerform"
			.andExpect(model().attribute("Customer", instanceOf(Customer.class)));		// Verifica que el modelo contenga un atributo "Customer" con el Customero esperado para editar
	}
	
	@Test
	void testDelete() throws Exception {
		
		Integer id = 1;
		
		mockMvc.perform(get("/Customer/delete/1"))		// Realiza una solicitud GET a la URL "/Customer/delete/1"
			.andExpect(status().is3xxRedirection())	// Verifica que la respuesta sea una redirección (código de estado 3xx)
			.andExpect(view().name("redirect:/Customers"));	// Verifica que se redirija a la URL "/Customers" después de eliminar el Customero
		
		verify(customerService).delete(id);		// Verifica que el método deleteCustomer del servicio haya sido llamado con el ID correcto
	}
	
}
