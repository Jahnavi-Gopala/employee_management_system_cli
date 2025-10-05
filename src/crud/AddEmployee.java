package crud;

import storage.DataStore;
import util.InputUtil;
import java.util.*;

public class AddEmployee {
    public static void execute() {
        if (DataStore.employees.size() >= DataStore.MAX_EMPLOYEES) {
            System.out.println("Cannot add more employees. Limit reached (8).");
            return;
        }

        int id = InputUtil.readInt("Enter Employee ID: ");

        for (Map<String, Object> emp : DataStore.employees) {
            if ((int) emp.get("id") == id) {
                System.out.println("Employee with this ID already exists!");
                return;
            }
        }

        String name = InputUtil.readString("Enter Name: ");
        String dept = InputUtil.readString("Enter Department: ");
        String role = InputUtil.readString("Enter Role: ");
        double salary = InputUtil.readDouble("Enter Salary: ");

        Map<String, Object> employee = new HashMap<>();
        employee.put("id", id);
        employee.put("name", name);
        employee.put("department", dept);
        employee.put("role", role);
        employee.put("salary", salary);

        DataStore.employees.add(employee);
        System.out.println("Employee added successfully!");
    }
}
