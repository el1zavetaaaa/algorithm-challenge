package algorithm.challenge.faang_practice.heap;

import java.util.Comparator;
import java.util.PriorityQueue;

public class MinimumAmountOfTimeToFillCups2335 {
    public static void main(String[] args) {
        System.out.println(fillCups(new int[]{1, 4, 2}));
        System.out.println(fillCups(new int[]{5, 4, 4}));
        System.out.println(fillCups(new int[]{5, 0, 0}));
    }

    public static int fillCups(int[] amount) {
        PriorityQueue<Integer> queue = new PriorityQueue<>(Comparator.reverseOrder());

        int count = 0;
        for (int i = 0; i < amount.length; i++) {
            if (amount[i] > 0) {
                queue.add(amount[i]);
            }
        }

        if (queue.size() == 1) {
            return queue.poll();
        }

        while (queue.size() > 1) {
            int element1 = queue.poll();
            int element2 = queue.poll();
            if (element1 - 1 > 0) queue.add(element1 - 1);
            if (element2 - 1 > 0) queue.add(element2 - 1);
            count++;
        }
        return queue.isEmpty() ? count : count + queue.poll();
    }
}
