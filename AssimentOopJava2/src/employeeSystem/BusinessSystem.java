package employeeSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class BusinessSystem {
    private static final ArrayList<Employee> employees = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {


        employees.add(new Manager(1, "Ahmed Ali", 15000.0, 5000.0));
        employees.add(new SalesPerson(2, "Sara Mohamed", 10000.0, 8000.0));
        employees.add(new Intern(3, "Omar Khaled", 2000.0));

        int choice;
        do {
            printMenu();
            choice = getIntInput();

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewAllEmployees();
                case 3 -> viewTotalPayroll();
                case 4 -> System.out.println("Total employees created so far: " + Employee.getEmployeeCount());
                case 0 -> System.out.println("\nThank you for using the system. Goodbye!\n");
                default -> System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║    Business Employee Management System       ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println("1. Add new employee");
        System.out.println("2. View all employees");
        System.out.println("3. View total payroll");
        System.out.println("4. Show total number of employees created");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int input = scanner.nextInt();
        scanner.nextLine();
        return input;
    }

    private static void addEmployee() {
        System.out.println("\n--- Add New Employee ---");

        System.out.print("Enter ID: ");
        int id = getIntInput();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Base Salary: ");
        double baseSalary = getDoubleInput();

        System.out.print("Employee Type (Manager / SalesPerson / Intern): ");
        String type = scanner.nextLine().trim().toLowerCase();

        Employee emp = null;

        switch (type) {
            case "manager" -> {
                System.out.print("Enter Bonus: ");
                double bonus = getDoubleInput();
                emp = new Manager(id, name, baseSalary, bonus);
            }
            case "salesperson", "sales" -> {
                System.out.print("Enter Commission: ");
                double commission = getDoubleInput();
                emp = new SalesPerson(id, name, baseSalary, commission);
            }
            case "intern" -> emp = new Intern(id, name, baseSalary);
            default -> System.out.println("Invalid type! Employee not added.");
        }

        if (emp != null) {
            employees.add(emp);
            System.out.println("Employee added successfully!\n");
        }
    }

    private static double getDoubleInput() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        return value;
    }

    private static void viewAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees in the system yet.\n");
            return;
        }

        System.out.println("\n=== All Employees ===");
        for (Employee e : employees) {
            e.displayInfo();
            System.out.printf("Final Salary: %.2f\n", e.calculateSalary());
            System.out.println("-".repeat(40));
        }
    }

    private static void viewTotalPayroll() {
        double total = employees.stream()
                .mapToDouble(Employee::calculateSalary)
                .sum();

        System.out.printf("Total Payroll for %d employee(s): %.2f\n\n",
                employees.size(), total);
    }
}