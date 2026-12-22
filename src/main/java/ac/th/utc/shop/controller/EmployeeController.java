
package ac.th.utc.shop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ac.th.utc.shop.model.Employee;
import ac.th.utc.shop.service.InMemoryEmployeeService;
import ac.th.utc.shop.service.EmployeeService;

@Controller
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public String list(Model model) {
        model.addAttribute("employees", employeeService.findAll());
        return "employee";
    }

    @GetMapping("/employee")
    public String one(@RequestParam Long id, Model model) {
        Employee employee = employeeService.findByEmId(id).orElse(null);

        model.addAttribute("employee", employee);
        return "employee-detail";
    }
}
