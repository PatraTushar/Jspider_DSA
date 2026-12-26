package Two_Pointer;

public class Q13 {

    static int binarySearch(int[] arr, int target) {

        // Time Complexity: O(log n)
        // Space Complexity: O(1)

        int n = arr.length;
        int low = 0;
        int high = n - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (arr[mid] == target) return mid;

            else if (target > arr[mid]) low = mid + 1;

            else high = mid - 1;
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] arr = {1, 4, 9, 19, 34, 69, 78, 89, 94, 99};
        int target = 78;

        int index = binarySearch(arr, target);

        if (index != -1) System.out.println(" Target element found at index " + index);
        else System.out.println(target + " is not present inside the array ");
    }
}
