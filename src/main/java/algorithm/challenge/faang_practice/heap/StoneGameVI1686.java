package algorithm.challenge.faang_practice.heap;

import java.util.PriorityQueue;

public class StoneGameVI1686 {
    public static void main(String[] args) {
        System.out.println(stoneGameVI(new int[]{2, 4, 3}, new int[]{1, 6, 7}));
    }

    public static int stoneGameVI(int[] aliceValues, int[] bobValues) {
        PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        for (int i = 0; i < aliceValues.length; i++) {
            queue.offer(new int[]{aliceValues[i] + bobValues[i], i});
        }

        int aliceScore = 0, bobScore = 0;
        boolean aliceTurn = true;
        while (!queue.isEmpty()) {
            int[] temp = queue.poll();

            if (aliceTurn) {
                aliceScore += aliceValues[temp[1]];
                aliceTurn = false;
            } else {
                bobScore += bobValues[temp[1]];
                aliceTurn = true;
            }
        }

        return Integer.compare(aliceScore, bobScore);
    }
}
