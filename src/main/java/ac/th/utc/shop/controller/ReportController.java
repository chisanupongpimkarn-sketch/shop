package ac.th.utc.shop.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import ac.th.utc.shop.service.ProductService;
@RestController
@RequiredArgsConstructor
public class ReportController {
    private final ProductService productService;

    @GetMapping("/report")
    public Map<String, Object> report() {
        return Map.of("count", productService.findAll().size());
    }
}