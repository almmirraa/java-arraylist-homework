import java.util.ArrayList;

public class P07_FindRoseIndexes {
    public static void main(String[] args) {
        ArrayList<String> flowers = new ArrayList<>();
        flowers.add("Rose");
        flowers.add("Lily");
        flowers.add("Rose");
        flowers.add("Tulip");
        flowers.add("Rose");

        System.out.println(flowers.indexOf("Rose"));
        System.out.println(flowers.lastIndexOf("Rose"));
    }
}
