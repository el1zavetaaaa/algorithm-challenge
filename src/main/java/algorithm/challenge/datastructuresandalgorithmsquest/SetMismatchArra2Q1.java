package algorithm.challenge.datastructuresandalgorithmsquest;

import java.util.Arrays;

public class SetMismatchQ1 {
    public static void main(String[] args) {
        Arrays.stream(findErrorNums(new int[]{1, 2, 2, 4})).forEach(System.out::println);
    }

    public static int[] findErrorNums(int[] nums) {
        int[] temp = new int[nums.length +1];
        int missing =0;
        int duplicate =0;
        for(int i =0; i<nums.length; i++){
            temp[nums[i]]++;
        }

        for(int i=0; i<temp.length; i++){
            if(temp[i] == 0){
                missing = i;
            }

            if(temp[i] == 2){
                duplicate = nums[i];
            }
        }

        return new int[]{duplicate,missing};
    }
}
