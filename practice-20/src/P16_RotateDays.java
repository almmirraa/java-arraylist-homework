import java.util.ArrayList;
import java.util.Collections;

public class P16_RotateDays {
    public static void main(String[] args) {
        ArrayList<String> days = new ArrayList<>();
        Collections.addAll(days, "Mon", "Tue", "Wed", "Thu", "Fri");

        Collections.rotate(days, 2);
        System.out.println(days);
    }
}
