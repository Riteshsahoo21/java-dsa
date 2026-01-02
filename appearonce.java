import java.util.*;
class NumberCount {
    static void findNums(int[] arr) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int x : arr) {
            freq.put(x, freq.getOrDefault(x, 0) + 1);
        }
        int once = -1;
        List<Integer> twice = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            if (e.getValue() == 1) {
                once = e.getKey();
            } else if (e.getValue() == 2) {
                twice.add(e.getKey());
            }
        }
        System.out.println("Appear once: " + once);
        System.out.println("Appear twice: " + twice);
    }
    public static void main(String[] args) {
        int[] arr = {5, 1, 2, 1, 2};
        findNums(arr);
    }
}
