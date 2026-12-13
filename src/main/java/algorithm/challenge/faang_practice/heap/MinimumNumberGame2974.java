package algorithm.challenge.faang_practice.heap;

import java.util.Arrays;
import java.util.PriorityQueue;

public class MinimumNumberGame2974 {
    public static void main(String[] args) {
        Arrays.stream(numberGame(new int[]{2,5})).forEach(System.out::println);
    }


    public static int[] numberGame(int[] nums) {
        final PriorityQueue<Integer> q = new PriorityQueue<>();
        final int[] result = new int[nums.length];

        for (int i =0; i<nums.length; i++){
            q.add(nums[i]);
        }

        int k =0;
        while(!q.isEmpty()){
            int first = q.poll();
            int second = q.poll();

            result[k++] = second;
            result[k++] = first;
        }

        return result;
    }
}
