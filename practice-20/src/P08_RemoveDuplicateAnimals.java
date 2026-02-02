import java.util.ArrayList;
import java.util.HashSet;

public class P08_RemoveDuplicateAnimals {
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>();
        animals.add("Cat");
        animals.add("Dog");
        animals.add("Cat");
        animals.add("Horse");

        animals = new ArrayList<>(new HashSet<>(animals));
        System.out.println(animals);
    }
}
