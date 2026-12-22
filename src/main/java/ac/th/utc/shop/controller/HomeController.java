package ac.th.utc.shop.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ac.th.utc.shop.service.ProductService;
import ac.th.utc.shop.service.EmployeeService;
@Controller
public class HomeController {
    private final ProductService productService;
    private final EmployeeService employeeService;
    private final String shopName;
    public HomeController(ProductService productService, EmployeeService employeeService,
                          @Value("${shop.name}") String shopName) {
        this.productService = productService;
        this.employeeService = employeeService;
        this.shopName = shopName;
    }
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("shopName", shopName);
        model.addAttribute("productCount", productService.findAll().size());
        model.addAttribute("employeeCount", employeeService.findAll().size());
        model.addAttribute("employees", employeeService.findAll());
        model.addAttribute("products", productService.findAll());
        return "home"; // → templates/home.html
    }
}