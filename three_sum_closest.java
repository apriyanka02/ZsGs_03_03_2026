package Biweekly_ZSGS;

import java.util.Arrays;

public class three_sum_closest {
    public static void main(String[] args) {
        int[]nums = {-1,2,1,-4};
        int target = 1;

        int close=nums[0]+nums[1]+nums[2];
        Arrays.sort(nums);

        for(int i=0;i<nums.length;i++)
        {
            int start=i+1;
            int end=nums.length-1;

            while(start<end) {
                int sum = nums[i] + nums[start] + nums[end];
                if (Math.abs(target - sum) < Math.abs(target - close)) {
                    close = sum;
                } else if (sum > target) {
                    end--;
                } else {
                    start++;
                }
            }
        }
        System.out.println(close);
    }
}
