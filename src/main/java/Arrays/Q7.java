package Arrays;

import java.util.HashMap;

public class Q7 {

    static void printAdjacentPairsEqualsTarget(int[] arr, int target) {

        int n = arr.length;

        for (int i = 1; i < n; i++) {

            if (arr[i - 1] + arr[i] == target) {

                System.out.print(arr[i - 1] + " " + arr[i]);

            }


        }

        System.out.println();
    }



    static void printOccurence(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            int count = 0;
            boolean visit = true;

            for (int j = 0; j < n; j++) {

                if (arr[i] == arr[j]) {

                    if (i < j) {

                        visit = false;
                        break;

                    }

                    count++;
                }
            }


            if (visit) {

                System.out.println(arr[i] + "->" + count);
            }

        }


    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int target = 5;
        printAdjacentPairsEqualsTarget(arr, target);

        int[] a1 = {3, 2, 5, 4, 1, 0, 5, 4, 1, 4};


        printOccurence(a1);

    }
}
