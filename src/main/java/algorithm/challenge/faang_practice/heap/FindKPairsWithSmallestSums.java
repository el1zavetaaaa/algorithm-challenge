package algorithm.challenge.faang_practice.heap;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class FindKPairsWithSmallestSums {

    public static void main(String[] args) {
        kSmallestPairs(new int[]{1, 1, 2}, new int[]{1, 2, 3}, 2);
    }

    public static List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        List<List<Integer>> answers = new ArrayList<>();

        for (int i = 0; i < nums1.length; i++) {
            queue.add(new int[]{nums1[i] + nums2[0], i, 0});
        }

        while (k-- > 0 && !queue.isEmpty()) {
            int[] smallest = queue.poll();

            int i = smallest[1];
            int j = smallest[2];
            answers.add(List.of(nums1[i], nums2[j]));

            if (j + 1 < nums2.length) {
                queue.offer(new int[]{nums1[i] + nums2[j + 1], i, j + 1});
            }
        }

        return answers;
    }
}
