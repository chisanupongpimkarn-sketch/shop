package ac.th.utc.shop.service;

import java.util.List;
import java.util.Optional;
import ac.th.utc.shop.model.Employee;

public interface EmployeeService {
    List<Employee> findAll();
    Optional<Employee> findByEmId(Long id);
    Employee save(Employee employee);
}