interface OvertimeEligible {
    double calculateOvertime(int hours);
}

abstract class Employee {
    private final int id;
    private final String name;
    private final double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void markAttendance() {
        System.out.println(name + " is present");
    }

    public abstract double calculateBonus();

    public double calculateTotalSalary() {
        return salary + calculateBonus();
    }
}

class Developer extends Employee implements OvertimeEligible {
    Developer(int id, String name) {
        super(id, name, 60000);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10;
    }

    @Override
    public double calculateOvertime(int hours) {
        return hours * 500.0;
    }
}

class Manager extends Employee {

    Manager(int id, String name) {
        super(id, name, 90000);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.20;
    }
}
class Intern extends Employee implements OvertimeEligible {

    Intern(int id, String name) {
        super(id, name, 15000);
    }

    @Override
    public double calculateBonus() {
        return 0;
    }

    @Override
    public double calculateOvertime(int hours) {
        return hours * 100.0;
    }
}




public class employeePayment {

     public static void main(String[] args) {

        Employee developer = new Developer(1, "Rahul");
        Employee manager = new Manager(2, "Aman");
        Employee intern = new Intern(3, "Rohan");

        Employee[] employees = {
            developer, manager, intern
        };

        for (Employee emp : employees) {

            emp.markAttendance();

            System.out.println("Base Salary: " +
                               emp.getSalary());

            System.out.println("Bonus: " +
                               emp.calculateBonus());

            double total = emp.calculateTotalSalary();

            if (emp instanceof OvertimeEligible) {
                OvertimeEligible overtime =
                    (OvertimeEligible) emp;

                total += overtime.calculateOvertime(5);
            }

            System.out.println("Total Salary: " + total);
            System.out.println("-------------------");
        }
    }
    
}
