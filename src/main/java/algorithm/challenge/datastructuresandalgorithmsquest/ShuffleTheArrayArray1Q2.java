package algorithm.challenge.datastructuresandalgorithmsquest;

public class ShuffleTheArrayQ2 {
    public static void main(String[] args) {
        int[] result = shuffle(new int[]{2, 5, 1, 3, 4, 7}, 3);
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }
    }

    public static int[] shuffle(int[] nums, int n) {
        int[] result = new int[2*n];
        for (int i = 0; i < n; i++) {
            result[2*i] = nums[i];
            result[2*i +1] = nums[i+n];
        }

        return result;
    }
}
