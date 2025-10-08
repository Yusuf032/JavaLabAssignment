import java.util.*;

class Company {
    public static void main(String[] args) {
        ArrayList<String> employees = new ArrayList<>();
        employees.add("Yusuf");
        employees.add("Parth");

        HashSet<String> departments = new HashSet<>();
        departments.add("HR");
        departments.add("IT");

        HashMap<Integer, String> empMap = new HashMap<>();
        empMap.put(1, "Yusuf");
        empMap.put(2, "Parth");

        System.out.println(employees);
        System.out.println(departments);
        System.out.println(empMap);
    }
}
