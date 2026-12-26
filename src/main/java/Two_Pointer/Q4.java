package Two_Pointer;

import java.util.Arrays;

public class Q4 {

    static void swap(int[] arr, int i, int j) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void moveZeroes(int[] arr) {

        int n = arr.length;

        int p = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] != 0) {

                swap(arr, i, p);
                p++;
            }


        }


    }

    public static void main(String[] args) {

        int[] arr = {3, 0, 2, 0, 0, 4, 1};
        moveZeroes(arr);
        System.out.println(Arrays.toString(arr));
    }
}
