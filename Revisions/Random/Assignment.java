package Revisions;

// import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Employee ID: " + id + ", Name: " + name + ", Department: " + department + ", Salary: " + salary);
    }

    // Getters and setters if needed

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}

class EmployeeManagementSystem {
    private Map<Integer, Employee> employees;

    public EmployeeManagementSystem() {
        this.employees = new HashMap<>();
    }

    public void addEmployee(int id, String name, String department, double salary) {
        if (id <= 0 || employees.containsKey(id)) {
            System.out.println("Invalid Employee ID or ID already exists.");
            return;
        }
        Employee newEmployee = new Employee(id, name, department, salary);
        employees.put(id, newEmployee);
        System.out.println("Employee added successfully.");
    }

    public void updateEmployeeDetails(int id, String newName, String newDepartment, double newSalary) {
        Employee employee = employees.get(id);
        if (employee != null) {
            if (newName != null) {
                employee.setName(newName);
            }
            if (newDepartment != null) {
                employee.setDepartment(newDepartment);
            }
            if (newSalary > 0) {
                employee.setSalary(newSalary);
            }
            System.out.println("Employee details updated successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void deleteEmployee(int id) {
        if (employees.containsKey(id)) {
            employees.remove(id);
            System.out.println("Employee deleted successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    public void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            System.out.println("List of all employees:");
            for (Employee employee : employees.values()) {
                employee.displayDetails();
            }
        }
    }

    public void searchEmployeeById(int id) {
        Employee employee = employees.get(id);
        if (employee != null) {
            System.out.println("Employee found:");
            employee.displayDetails();
        } else {
            System.out.println("Employee not found.");
        }
    }
}

public class Assignment {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeManagementSystem empSystem = new EmployeeManagementSystem();

        while (true) {
            System.out.println("\nEmployee Management System");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee Details");
            System.out.println("3. Delete Employee");
            System.out.println("4. Display All Employees");
            System.out.println("5. Search for Employee");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume the newline character

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();  // Consume the newline character
                    System.out.print("Enter Employee Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Employee Department: ");
                    String department = scanner.nextLine();
                    System.out.print("Enter Employee Salary: ");
                    double salary = scanner.nextDouble();
                    empSystem.addEmployee(id, name, department, salary);
                    break;

                case 2:
                    System.out.print("Enter Employee ID to update details: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();  // Consume the newline character
                    System.out.print("Enter new Employee Name (Press Enter to skip): ");
                    String updateName = scanner.nextLine();
                    System.out.print("Enter new Employee Department (Press Enter to skip): ");
                    String updateDepartment = scanner.nextLine();
                    System.out.print("Enter new Employee Salary (Press Enter to skip): ");
                    double updateSalary = scanner.nextDouble();
                    empSystem.updateEmployeeDetails(updateId, updateName, updateDepartment, updateSalary);
                    break;

                case 3:
                    System.out.print("Enter Employee ID to delete: ");
                    int deleteId = scanner.nextInt();
                    empSystem.deleteEmployee(deleteId);
                    break;

                case 4:
                    empSystem.displayAllEmployees();
                    break;

                case 5:
                    System.out.print("Enter Employee ID to search: ");
                    int searchId = scanner.nextInt();
                    empSystem.searchEmployeeById(searchId);
                    break;

                case 6:
                    System.out.println("Exiting Employee Management System. Goodbye!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        }
    }
}

