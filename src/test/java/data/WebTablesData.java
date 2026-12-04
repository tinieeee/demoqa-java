package data;

import java.util.List;

public class WebTablesData {
    // Default employee names expected when the Web Tables page loads
    public static final List<String> DEFAULT_EMPLOYEES = List.of("Cierra", "Alden", "Kierra");

    // Record representing an employee update payload
    public record EmployeeUpdate(
            String currentName,
            String firstName,
            String lastName,
            String email,
            String age,
            String salary,
            String department) {
    }

    // Updated employee records used to verify form edits and persistence
    public static final List<EmployeeUpdate> UPDATED_EMPLOYEES = List.of(
            new EmployeeUpdate("Cierra", "Carlos", "Reyes", "carlos.reyes@example.com", "34", "85000",
                    "Quality Engineering"),
            new EmployeeUpdate("Alden", "Andrea", "Gomez", "andrea.gomez@example.com", "28", "72000",
                    "Product Management"),
            new EmployeeUpdate("Kierra", "Kevin", "Lim", "kevin.lim@example.com", "31", "68000", "DevOps"));

}
