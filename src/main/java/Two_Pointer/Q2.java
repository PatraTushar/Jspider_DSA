package Two_Pointer;

public class Q2 {

    static boolean palindromeArray(int[] arr) {

        int n = arr.length;
        int left = 0;
        int right = n - 1;

        while (left < right) {

            if (arr[left] != arr[right]) return false;

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        // check if the given array is not palindrome

        int[] arr = {3, 2, 1, 2, 3};
        System.out.println(palindromeArray(arr));
        System.out.println();
    }
}
