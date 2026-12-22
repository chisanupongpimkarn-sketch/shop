package ac.th.utc.shop.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import ac.th.utc.shop.model.Employee;
import org.springframework.stereotype.Service;

@Service
public class InMemoryEmployeeService implements EmployeeService {
    private final List<Employee> employees = new ArrayList<>();
    private long nextId = 1;
    public InMemoryEmployeeService() {
        save(new Employee(null, "ชิษณุพงศ์", 100000));
        save(new Employee(null, "ทนงทวย", 20000));
        save(new Employee(null, "อำนาจ", 1000));
        save(new Employee(null, "สมยศ", 550));
    }
    @Override
    public List<Employee> findAll() {
        return employees;
    }
    @Override
    public Optional<Employee> findById(Long id) {
        return employees.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }
    @Override
    public Optional<Employee> findByEmId(Long id) {
        return employees.stream()
                .filter(e -> Objects.equals(e.getId(), id))
                .findFirst();
    }
    @Override
    public Employee save(Employee employee) {
        employee.setId(nextId++);
        employees.add(employee);
        return employee;
    }
}