import java.util.ArrayList;
import java.util.Arrays;

public class P06_CheckSublist {
    public static void main(String[] args) {
        ArrayList<String> sports = new ArrayList<>(
                Arrays.asList("Football", "Basketball", "Tennis", "Hockey")
        );

        ArrayList<String> sub = new ArrayList<>(
                Arrays.asList("Football", "Tennis")
        );

        System.out.println(sports.containsAll(sub));
    }
}
