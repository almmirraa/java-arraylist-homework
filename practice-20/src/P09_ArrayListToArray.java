import java.util.ArrayList;

public class P09_ArrayListToArray {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();
        cities.add("Paris");
        cities.add("London");

        String[] array = cities.toArray(new String[0]);
        for (String c : array) {
            System.out.println(c);
        }
    }
}
