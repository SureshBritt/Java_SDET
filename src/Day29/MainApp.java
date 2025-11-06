package Day29;

import java.io.IOException;
import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        System.out.println("=== Employee Management System ===");

        while (true) {
            System.out.println("\n1. Add Employee");
            System.out.println("2. Display All");
            System.out.println("3. Save to File");
            System.out.println("4. Load from File");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        service.addEmployee(new Employee(id, name, salary, dept));
                        break;

                    case 2:
                        service.listEmployees();
                        break;

                    case 3:
                        FileHandler.saveToFile(service.getAllEmployees());
                        break;

                    case 4:
                        List<Employee> loaded = FileHandler.readFromFile();
                        System.out.println("\n📂 Loaded from file:");
                        loaded.forEach(System.out::println);
                        break;

                    case 5:
                        System.out.println("Exiting... Goodbye!");
                        sc.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Error: " + e.getMessage());
            }
        }
    }
}
