package employee_management;

public abstract class Employee {
    private int employeeId;
    private String name;

    public Employee(int employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public abstract double calculatePay();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employee)) return false;
        Employee other = (Employee) obj;
        return this.employeeId == other.employeeId && this.name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return employeeId + name.hashCode();
    }

    @Override
    public String toString() {
        return "ID: " + employeeId + ", Name: " + name + ", Pay: " + calculatePay();
    }
}

