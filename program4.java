import java.util.*;

public class program4 {
    public static void main(String[] args) {
        int[] arr = {1,2,8,9,12,46,76,82,15,20,30};

        // Map to store counts for 1 to 9
        Map<Integer, Integer> countMap = new LinkedHashMap<>();

        // Initialize keys 1 to 9 with 0
        for (int i = 1; i <= 9; i++) {
            countMap.put(i, 0);
        }

        // Count multiples
        for (int num : arr) {
            for (int i = 1; i <= 9; i++) {
                if (num % i == 0) {
                    countMap.put(i, countMap.get(i) + 1);
                }
            }
        }

        System.out.println(countMap);
    }
}
