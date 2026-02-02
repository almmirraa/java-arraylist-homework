import java.util.ArrayList;

public class P17_RemoveNulls {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Ali");
        students.add(null);
        students.add("Sara");

        students.removeIf(s -> s == null);
        System.out.println(students);
    }
}
