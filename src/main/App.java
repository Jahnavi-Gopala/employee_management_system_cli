package main;

import crud.*;
import util.InputUtil;

public class App {
    public static void main(String[] args) {
        menu();
    }

    public static void menu() {
        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");

            int choice = InputUtil.readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> AddEmployee.execute();
                case 2 -> ViewEmployees.execute();
                case 3 -> SearchEmployee.execute();
                case 4 -> UpdateEmployee.execute();
                case 5 -> DeleteEmployee.execute();
                case 6 -> {
                    System.out.println("Exiting program. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
