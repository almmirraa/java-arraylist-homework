import java.util.ArrayList;

public class P20_NestedDepartments {
    public static void main(String[] args) {
        ArrayList<ArrayList<String>> departments = new ArrayList<>();

        ArrayList<String> it = new ArrayList<>();
        it.add("Alice");
        it.add("Bob");

        ArrayList<String> hr = new ArrayList<>();
        hr.add("John");

        departments.add(it);
        departments.add(hr);

        System.out.println(departments);
    }
}
