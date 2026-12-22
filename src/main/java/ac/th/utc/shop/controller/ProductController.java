package ac.th.utc.shop.controller;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import ac.th.utc.shop.model.Product;
import ac.th.utc.shop.service.ProductService;
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping("/")
    public String home(){
        return "Hello Spring Boot!";
    }

    @GetMapping
    public List<Product> list() {
        return productService.findAll();
    }

    @GetMapping("/{id}")
    public Product one(@PathVariable Long id) {
        return productService.findById(id).orElse(null);
    }

    @GetMapping("/add")
    public Product add(@RequestParam String name,
                       @RequestParam double price,
                       @RequestParam int stock) {

        return productService.save(new Product(null, name, price, stock));
    }
}