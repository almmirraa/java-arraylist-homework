import java.util.ArrayList;
import java.util.Arrays;

public class P10_ArrayToArrayList {
    public static void main(String[] args) {
        Integer[] nums = {1, 2, 3, 4};
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(nums));
        System.out.println(list);
    }
}
