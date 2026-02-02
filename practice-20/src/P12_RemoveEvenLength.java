import java.util.ArrayList;

public class P12_RemoveEvenLength {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Anna");
        names.add("Bob");
        names.add("Alex");

        names.removeIf(s -> s.length() % 2 == 0);
        System.out.println(names);
    }
}
