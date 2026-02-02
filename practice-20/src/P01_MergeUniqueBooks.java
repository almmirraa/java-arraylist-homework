import java.util.ArrayList;
import java.util.HashSet;

public class P01_MergeUniqueBooks {
    public static void main(String[] args) {

        ArrayList<String> books1 = new ArrayList<>();
        books1.add("Clean Code");
        books1.add("Effective Java");
        books1.add("Design Patterns");

        ArrayList<String> books2 = new ArrayList<>();
        books2.add("Effective Java");
        books2.add("Java Concurrency");
        books2.add("Clean Code");

        HashSet<String> uniqueBooks = new HashSet<>();
        uniqueBooks.addAll(books1);
        uniqueBooks.addAll(books2);

        ArrayList<String> result = new ArrayList<>(uniqueBooks);

        System.out.println("Merged unique books:");
        System.out.println(result);
    }
}
