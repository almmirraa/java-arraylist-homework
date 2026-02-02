import java.util.ArrayList;

public class P19_ReplaceWithLength {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");

        ArrayList<Integer> lengths = new ArrayList<>();
        for (String f : fruits) {
            lengths.add(f.length());
        }
        System.out.println(lengths);
    }
}
