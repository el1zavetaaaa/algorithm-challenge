package algorithm.challenge.faang_practice.heap;

import java.util.PriorityQueue;
import java.util.Random;

public class FindTheKthLargestIntegerInTheArray1985 {
    public static void main(String[] args) {
        System.out.println(kthLargestNumber(new String[]{"3", "6", "7", "10"}, 4));
    }

    public static String kthLargestNumber2(String[] nums, int k) {
        PriorityQueue<String> queue = new PriorityQueue<>((a, b) -> compareString(b, a));

        for (int i = 0; i < nums.length; i++) {
            queue.offer(nums[i]);
        }

        for (int i = 0; i < k - 1; i++) {
            queue.poll();
        }

        return queue.poll();
    }

    public static String kthLargestNumber(String[] nums, int k) {
        int lo = 0;
        int high = nums.length - 1;

        while (lo < high) {
            int pivot = partition(nums, lo, high);
            if (pivot == k - 1) return nums[pivot];
            if (pivot < k - 1) lo = pivot + 1;
            else high = pivot - 1;
        }

        return nums[lo];
    }

    private static int partition(String[] a, int lo, int high) {
        int p = lo;
        int pivot = new Random().nextInt(lo, high);
        String targetVal = a[pivot];
        swap(a, pivot, high);
        for (int i = lo; i < high; i++) {
            if (compareString(a[i], targetVal) > 0) swap(a, p++, i);
        }
        swap(a, p, high);
        return p;
    }

    private static int compareString(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return Integer.compare(s1.length(), s2.length());
        }

        return s1.compareTo(s2);
    }

    private static void swap(String[] a, int i1, int i2) {
        String temp = a[i1];
        a[i1] = a[i2];
        a[i2] = temp;
    }
}
