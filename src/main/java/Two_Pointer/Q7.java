package Two_Pointer;

import java.util.Arrays;

public class Q7 {

    static double[] subArrayAverage(long[] arr, int k) {

        int n = arr.length;

        int left = 0;
        double sum = 0;
        double[] res = new double[n - k + 1];
        int i = 0;


        for (int right = 0; right < n; right++) {

            sum += arr[right];

            if (right - left + 1 == k) {

                double average = sum / k;
                res[i++] = average;
                sum -= arr[left];
                left++;

            }

        }

        return res;
    }

    public static void main(String[] args) {

        // find average of all subarrays of size k and store them in separate array using sliding window

        long[] arr = {1, 2, 3, 4, 5};
        int k = 3;
        double[] result = subArrayAverage(arr, k);
        System.out.println(Arrays.toString(result));
    }
}
