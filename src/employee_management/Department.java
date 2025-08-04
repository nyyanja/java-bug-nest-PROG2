package employee_management;

import java.util.HashSet;
import java.util.Set;

public class Department {
    private String name;
    private Set<Employee> employees;

    public Department(String name) {
        this.name = name;
        this.employees = new HashSet<>();
    }

    public boolean addEmployee(Employee employee) {
        if (employees.contains(employee)) {
            System.out.println("Employé déjà présent dans le département.");
            return false;
        } else {
            employees.add(employee);
            return true;
        }
    }

    public void showEmployeeDetails() {
        System.out.println("Département : " + name);
        for (Employee e : employees) {
            System.out.println(e);
        }
    }
}
