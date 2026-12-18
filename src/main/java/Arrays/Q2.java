package Arrays;

import java.util.Arrays;

public class Q2 {

    static void swap(int[] arr, int a, int b) {

        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    static void reverse(int[] arr) {

        int n = arr.length;
        int i = 0;
        int j = n - 1;

        while (i < j) {

            swap(arr, i, j);
            i++;
            j--;
        }
    }


    static void printSecondHalfInReverseOrder(int[] arr) {

        int n = arr.length;
        int half = n / 2;

        swap(arr, half, n - 1);

        for (int i = n / 2; i < n; i++) {

            System.out.print(arr[i]+" ");
        }


    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        reverse(arr);
        System.out.println(Arrays.toString(arr));

        int[] arr1={10,20,30,40,50};
        printSecondHalfInReverseOrder(arr1);

    }
}
