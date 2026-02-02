import java.util.ArrayList;
import java.util.Comparator;

public class P18_SecondLongestMovie {
    public static void main(String[] args) {
        ArrayList<String> movies = new ArrayList<>();
        movies.add("Avatar");
        movies.add("Interstellar");
        movies.add("Up");

        movies.sort(Comparator.comparingInt(String::length).reversed());
        System.out.println(movies.get(1));
    }
}
