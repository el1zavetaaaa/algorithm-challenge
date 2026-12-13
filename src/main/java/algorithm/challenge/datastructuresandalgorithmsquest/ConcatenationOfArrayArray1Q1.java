package algorithm.challenge.datastructuresandalgorithmsquest;

public class ConcatenationOfArrayQ1 {

    public static void main(String[] args) {
        int[] result = getConcatenation(new int[]{1,2,1});
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }
    }

    public static int[] getConcatenation(int[] nums) {
        int [] arr2 = new int[2*nums.length];
        int n = nums.length;
        for(int i =0; i<nums.length; i++){
            arr2[i]= nums[i];
            arr2[n+i]= nums[i];
        }
        return arr2;
    }
}
