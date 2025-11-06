package Day29;

import java.util.ArrayList;
import java.util.List;

public class EmployeeService {
    private List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee emp) {
        employees.add(emp);
    }

    public void listEmployees() {
        System.out.println("\n=== Employee List ===");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }
}
