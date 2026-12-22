package ac.th.utc.shop.service;

import java.util.List;
import java.util.Optional;
import ac.th.utc.shop.model.Employee;
import java.util.Objects;

public interface EmployeeService {
    List<Employee> findAll();
    Optional<Employee> findByEmId(Long id);
    Employee save(Employee employee);
    Optional<Employee> findById(Long id);
}