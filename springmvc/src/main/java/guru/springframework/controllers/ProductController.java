package guru.springframework.controllers;

import guru.springframework.domain.Product;
import guru.springframework.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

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
		
		return "productlist";		// El nombre de la vista que se va a renderizar, en este caso, "products.html".
	}
	
	@GetMapping("/product/{id}")
	public String getProductById(@PathVariable Integer id, Model model) {
		
		model.addAttribute("product", productService.getProductById(id));	// Aquí se está obteniendo un producto con ID 1, pero en una aplicación real, el ID se pasaría como un parámetro de la URL.
		
		return "product";		// El nombre de la vista que se va a renderizar, en este caso, "product.html".
	}
	
	@GetMapping("/product/new")
	public String newProduct(Model model) {
		
		model.addAttribute("product", new Product());	// Aquí se está creando un nuevo producto vacío para el formulario de creación.
		
		return "productform";	// El nombre de la vista que se va a renderizar, en este caso, "productform.html".
	}
	
	@PostMapping("/product")
	public String saveOrUpdateProduct(Product product) {
		
		Product savedProduct = productService.saveOrUpdateProduct(product);	// Aquí se está guardando o actualizando el producto utilizando el servicio.
		
		return "redirect:/product/" + savedProduct.getId();	// Redirige a la página del producto recién guardado o actualizado.
	}
	
	@GetMapping("/product/edit/{id}")
	public String editProduct(@PathVariable Integer id, Model model) {
		
		model.addAttribute("product", productService.getProductById(id));	// Aquí se está obteniendo el producto a editar utilizando su ID.
		
		return "productform";	// El nombre de la vista que se va a renderizar, en este caso, "productform.html", que se reutiliza para la edición.
	}
	
	@GetMapping("/product/delete/{id}")
	public String deleteProduct(@PathVariable Integer id) {
		
		productService.deleteProduct(id);	// Aquí se está eliminando el producto utilizando su ID.
		
		return "redirect:/products";	// Redirige a la lista de productos después de eliminar el producto.
	}
}
