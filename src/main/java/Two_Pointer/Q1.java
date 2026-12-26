package Two_Pointer;

import java.util.Arrays;

public class Q1 {

    static void swap(int[] arr, int i, int j) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void reverse(int[] arr, int left, int right) {

        while (left < right) {

            swap(arr, left, right);

            left++;
            right--;
        }
    }


    static void reverseI(int[] arr) {

        int n = arr.length;

        for (int i = 0, j = n - 1; i < n / 2; i++, j--) {


            swap(arr, i, j);
        }
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        reverse(arr, 0, arr.length - 1);
        // reverseI(arr);
        System.out.println(Arrays.toString(arr));

    }
}
