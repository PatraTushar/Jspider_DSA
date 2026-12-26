package Two_Pointer;

public class Q9 {

    static int findSmallest(int[] arr, int target) {

        int n = arr.length;
        int sum = 0;
        int smallest = n;
        int left = 0;

        for (int right = 0; right < n; right++) {

            sum += arr[right];

            if (sum >= target) {

                smallest = Math.min(smallest, right - left + 1);
                sum -= arr[left];
                left++;
            }
        }

        while (sum >= target) {

            sum -= arr[left];
            smallest = Math.min(smallest, n - left);
            left++;

        }

        return smallest;


    }

    public static void main(String[] args) {

        // find the length of the smallest subarray whose sum>=target

        int[] arr = {3, 2, 1, 1, 2, 3, 4};
        int target = 6;
        System.out.println(findSmallest(arr, target));
    }
}
