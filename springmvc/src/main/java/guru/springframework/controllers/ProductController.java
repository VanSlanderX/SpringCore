package guru.springframework.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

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
	
	@GetMapping("/product/{id}")
	public String getProductById(@PathVariable Integer id, Model model) {
		
		model.addAttribute("product", productService.getProductById(id));	// Aquí se está obteniendo un producto con ID 1, pero en una aplicación real, el ID se pasaría como un parámetro de la URL.
		
		return "product";		// El nombre de la vista que se va a renderizar, en este caso, "product.html".
	}
	
}
