package guru.springframework.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import guru.springframework.services.ProductService;

@Controller
public class ProductController {

	private ProductService productService;
	
	@Autowired
	public void setProductService(ProductService productService) {
		this.productService = productService;
	}
	
	@GetMapping("/products")
	public String listProducts(Model model) {
		
		model.addAttribute("products", productService.listAll());
		
		return "products";		// El nombre de la vista que se va a renderizar, en este caso, "products.html".
	}
	
}
