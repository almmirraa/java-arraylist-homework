import java.util.ArrayList;

public class P04_RemoveBanana {
    public static void main(String[] args) {

        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Banana");
        fruits.add("Grape");

        fruits.removeIf(fruit -> fruit.equals("Banana"));

        System.out.println(fruits);
    }
}
