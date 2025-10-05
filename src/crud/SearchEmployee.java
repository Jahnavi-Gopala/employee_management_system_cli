package crud;

import storage.DataStore;
import util.InputUtil;
import java.util.*;

public class SearchEmployee {
    public static void execute() {
        int choice = InputUtil.readInt("Search by (1) ID or (2) Name: ");
        boolean found = false;

        if (choice == 1) {
            int id = InputUtil.readInt("Enter ID: ");
            for (Map<String, Object> emp : DataStore.employees) {
                if ((int) emp.get("id") == id) {
                    System.out.println("Employee Found: " + emp);
                    found = true;
                }
            }
        } else if (choice == 2) {
            String name = InputUtil.readString("Enter Name: ");
            for (Map<String, Object> emp : DataStore.employees) {
                if (emp.get("name").toString().equalsIgnoreCase(name)) {
                    System.out.println("Employee Found: " + emp);
                    found = true;
                }
            }
        }
        if (!found) System.out.println("Employee not found.");
    }
}
