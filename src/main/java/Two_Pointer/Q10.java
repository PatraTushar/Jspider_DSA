package Two_Pointer;

import java.util.Arrays;

public class Q10 {

    static int[] maximumSum(int[] arr) {

        int n = arr.length;
        int left = 0;
        int maxSum = Integer.MIN_VALUE;
        int length = 0;
        int sum = 0;


        for (int right = 0; right < n; right++) {

            sum += arr[right];

            if (sum < 0) {


                sum = 0;
                left++;
            }

            maxSum = Math.max(sum, maxSum);
            length = Math.max(length, right - left + 1);


        }

        return new int[]{maxSum, length};

    }

    public static void main(String[] args) {

        // find the maximum sum subarray from the given array
        // o/p:- maximum sum and its length

        int[] arr = {2, -1, 3, -4, 5, 6, -2};
        int[] res = maximumSum(arr);
        System.out.println(Arrays.toString(res));
    }
}
