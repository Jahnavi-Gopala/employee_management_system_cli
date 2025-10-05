package crud;

import storage.DataStore;
import java.util.*;

public class ViewEmployees {
    public static void execute() {
        if (DataStore.employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println("\n===== Employee List =====");
        System.out.printf("%-5s %-15s %-15s %-15s %-10s\n", "ID", "Name", "Department", "Role", "Salary");
        for (Map<String, Object> emp : DataStore.employees) {
            System.out.printf("%-5s %-15s %-15s %-15s %-10.2f\n",
                    emp.get("id"),
                    emp.get("name"),
                    emp.get("department"),
                    emp.get("role"),
                    emp.get("salary"));
        }
    }
}
