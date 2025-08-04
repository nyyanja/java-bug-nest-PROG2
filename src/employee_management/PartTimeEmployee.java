package employee_management;

public class PartTimeEmployee extends Employee {
    private double hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(int employeeId, String name, double hoursWorked, double hourlyRate) {
        super(employeeId, name);
        setHoursWorked(hoursWorked);
        setHourlyRate(hourlyRate);
    }

    public void setHoursWorked(double hoursWorked) {
        if (hoursWorked >= 0) {
            this.hoursWorked = hoursWorked;
        } else {
            System.out.println("Heures invalides !");
        }
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate > 0) {
            this.hourlyRate = hourlyRate;
        } else {
            System.out.println("Taux horaire invalide !");
        }
    }

    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}
