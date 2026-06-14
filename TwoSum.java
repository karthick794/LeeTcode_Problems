import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    static int[] numbers = {2, 7, 10, 9};
    static int target = 9;

    public static void main(String[] args) {

        System.out.println(Arrays.toString(twosum(numbers, target)));
    }

    public static int[] twosum(int[] numbers, int target) {

        Map<Integer, Integer> numMap = new HashMap<>();

        for (int i = 0; i < numbers.length; i++) {

            int comp = target - numbers[i];

            if (numMap.containsKey(comp)) {

                return new int[]{numMap.get(comp), i};

            } else {

                numMap.put(numbers[i], i);
            }
        }

        throw new IllegalArgumentException("No match");
    }
}