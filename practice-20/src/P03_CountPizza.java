import java.util.ArrayList;

public class P03_CountPizza {
    public static void main(String[] args) {

        ArrayList<String> foods = new ArrayList<>();
        foods.add("Pizza");
        foods.add("Burger");
        foods.add("Pizza");
        foods.add("Pasta");
        foods.add("Pizza");

        int count = 0;

        for (String food : foods) {
            if (food.equals("pizza")) {
                count++;
            }
        }

        System.out.println("pizza appears " + count + " times");
    }
}
