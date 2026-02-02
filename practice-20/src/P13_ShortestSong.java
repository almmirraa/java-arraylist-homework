import java.util.ArrayList;

public class P13_ShortestSong {
    public static void main(String[] args) {
        ArrayList<String> songs = new ArrayList<>();
        songs.add("Hello");
        songs.add("Sky");
        songs.add("Wonderful");

        String shortest = songs.get(0);
        for (String s : songs) {
            if (s.length() < shortest.length()) {
                shortest = s;
            }
        }
        System.out.println(shortest);
    }
}
