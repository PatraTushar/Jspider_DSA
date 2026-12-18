package Arrays;

import java.util.Arrays;

public class Q5 {

    static int[] findEven(int[] arr) {

        int count = 0;

        for (int ele : arr) {

            if (ele % 2 == 0) count++;
        }
        int[] res = new int[count];
        int i = 0;

        for (int ele : arr) {

            if (ele % 2 == 0) {
                res[i++] = ele;

            }
        }

        return res;
    }

    public static void main(String[] args) {

        int[] arr = {3, 8, 7, 6, 5, 11, 12, 15, 2};
        int[] res = findEven(arr);
        System.out.println(Arrays.toString(res));

    }
}
