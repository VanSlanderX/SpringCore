package guru.springframework;

import static org.junit.jupiter.api.Assertions.assertEquals;

import guru.springframework.services.HelloWorldService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"classpath:/spring/helloworld-config.xml"})
public class GermanIntegrationTest {

	@Autowired
	HelloWorldService helloWorldService;
	
	@Test
	public void testHelloWorld() {
		String expected = "Hallo Welt!";
		String actual = helloWorldService.getGreeting();
		
		// Verificar que el saludo en alemán es correcto
		assertEquals(expected, actual);
	}
}
