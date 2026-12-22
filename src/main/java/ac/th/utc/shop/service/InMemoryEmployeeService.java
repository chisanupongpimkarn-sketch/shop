package ac.th.utc.shop.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import ac.th.utc.shop.model.Employee;
import org.springframework.stereotype.Service;

@Service
public class InMemoryEmployeeService implements EmployeeService {
    private final List<Employee> employees = new ArrayList<>();
    private long nextId = 1;
    public InMemoryEmployeeService() {
        save(new Employee(null, "นัฏฐวัฒน์", 100000));
        save(new Employee(null, "ทนงทวย", 20000));
        save(new Employee(null, "อำนาจ", 1000));
        save(new Employee(null, "สมยศ", 550));
    }
    @Override
    public List<Employee> findAll() {
        return employees;
    }
    @Override
    public Optional<Employee> findByEmId(Long id) {
        return employees.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }
    @Override
    public Employee save(Employee employee) {
        employee.setId(nextId++);
        employees.add(employee);
        return employee;
    }
}