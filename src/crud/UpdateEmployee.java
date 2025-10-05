package crud;

import storage.DataStore;
import util.InputUtil;
import java.util.*;

public class UpdateEmployee {
    public static void execute() {
        int id = InputUtil.readInt("Enter Employee ID to update: ");
        for (Map<String, Object> emp : DataStore.employees) {
            if ((int) emp.get("id") == id) {
                System.out.println("1. Department\n2. Role\n3. Salary");
                int option = InputUtil.readInt("What do you want to update? ");

                switch (option) {
                    case 1 -> emp.put("department", InputUtil.readString("Enter new Department: "));
                    case 2 -> emp.put("role", InputUtil.readString("Enter new Role: "));
                    case 3 -> emp.put("salary", InputUtil.readDouble("Enter new Salary: "));
                    default -> System.out.println("Invalid option.");
                }
                System.out.println("Employee updated successfully!");
                return;
            }
        }
        System.out.println("Employee not found.");
    }
}
