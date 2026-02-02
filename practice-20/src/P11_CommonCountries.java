import java.util.ArrayList;

public class P11_CommonCountries {
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>();
        ArrayList<String> b = new ArrayList<>();

        a.add("USA"); a.add("France"); a.add("Japan");
        b.add("France"); b.add("Germany"); b.add("Japan");

        a.retainAll(b);
        System.out.println(a);
    }
}
