package employeeSystem;

public abstract class Employee {
    private int id;
    private String name;
    private double baseSalary;


    private static int employeeCount = 0;

    // Constructor
    public Employee(int id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
        employeeCount++;               // increment every time an employee is created
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }


    public abstract double calculateSalary();

    // Concrete method
    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Role: " + getRole());
    }

    // Helper to show the role (used for bonus)
    public String getRole() {
        if (this instanceof Manager) return "Manager";
        if (this instanceof SalesPerson) return "SalesPerson";
        if (this instanceof Intern) return "Intern";
        return "Employee";
    }
}