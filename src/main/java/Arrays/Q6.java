package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q6 {

    static void printAdjacent(int[] arr) {

        int n = arr.length;
        List<int[]> list = new ArrayList<>();

        for (int i = 1; i < n; i++) {

            list.add(new int[]{arr[i - 1], arr[i]});

        }

        for (int[] ele : list) {

            System.out.println(Arrays.toString(ele));
        }


    }

    static void printAdjacentI(int[] arr) {

        int n = arr.length;
        for (int i = 1; i < n; i++) {

            System.out.println(arr[i - 1] + " " + arr[i]);

        }


    }


    static int[][] printPairs(int[] arr) {

        int n = arr.length;
        int[][] res = new int[n - 1][2];

        for (int i = 1; i < n; i++) {

            res[i - 1][0] = arr[i - 1];
            res[i - 1][1] = arr[i];
        }

        return res;
    }

    public static void main(String[] args) {

        // WAP TO PRINT ALL THE POSSIBLE ADJACENT PAIRS FROM THE ARRAY

        int[] arr = {1, 2, 3, 4, 5};
        printAdjacent(arr);

        System.out.println("----------------------------------------------------");

        printAdjacentI(arr);
        System.out.println();

        System.out.println("-------------------------------------------------");

        int[] num = {1, 2, 3, 4, 5};
        int[][] ans = printPairs(num);
        System.out.println(Arrays.deepToString(ans));


    }
}
