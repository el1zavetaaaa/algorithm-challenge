package algorithm.challenge.faang_practice.heap;

import java.util.Comparator;
import java.util.PriorityQueue;

public class TakeGiftsFromtheRichestPile2558 {

    public static void main(String[] args) {
        System.out.println(pickGifts(new int[]{25, 64, 9, 4, 100}, 4));
    }

    public static long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> q = new PriorityQueue<>(Comparator.reverseOrder());

        for (int i = 0; i < gifts.length; i++) {
            q.add(gifts[i]);
        }

        while (k != 0) {
            q.add((int) Math.round(Math.sqrt(q.poll())));
            k--;
        }

        return q.stream().mapToLong(Integer::longValue).sum();
    }
}
