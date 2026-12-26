package Two_Pointer;

public class Q8 {

    static int findLongest(int[] arr, int target) {

        int n = arr.length;
        int longest = 0;
        int left = 0;
        int sum = 0;

        for (int right = 0; right < n; right++) {

            sum += arr[right];

            if (sum > target) {

                sum -= arr[left];
                left++;

            }

            longest = Math.max(longest, right - left + 1);

        }

        return longest;

    }

    public static void main(String[] args) {

        // find the length of longest subarray whose sum is less than or equals to given target

        int[] arr = {3,5,1,1,1,1,1,8, 4, 7, 6, 1, 8, 2, 3};
        int target = 15;
        System.out.println(findLongest(arr, target));
    }
}
