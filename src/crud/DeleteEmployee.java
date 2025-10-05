package crud;

import storage.DataStore;
import util.InputUtil;
import java.util.*;

public class DeleteEmployee {
    public static void execute() {
        int id = InputUtil.readInt("Enter Employee ID to delete: ");
        Iterator<Map<String, Object>> iterator = DataStore.employees.iterator();
        while (iterator.hasNext()) {
            Map<String, Object> emp = iterator.next();
            if ((int) emp.get("id") == id) {
                iterator.remove();
                System.out.println("Employee deleted successfully!");
                return;
            }
        }
        System.out.println("Employee not found.");
    }
}
