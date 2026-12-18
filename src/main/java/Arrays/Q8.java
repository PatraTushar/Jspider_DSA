package Arrays;

import java.util.ArrayList;
import java.util.List;

public class Q8 {

    static void distinctElement(int[] arr) {

        //- visit = true → The element has not appeared before, so print it.
        //- visit = false → The element has already appeared before, so don't print it.


        int n = arr.length;


        for (int i = 0; i < n; i++) {

            boolean visit = true;

            for (int j = 0; j < i; j++) {

                if (arr[i] == arr[j]) {

                    visit = false;
                    break;
                }
            }

            if (visit) {

                System.out.print(arr[i] + " ");

            }

        }

        System.out.println();
    }


    static void findUnique(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            boolean seen = true;

            for (int j = 0; j < n; j++) {

                if (i != j && arr[i] == arr[j]) {

                    seen = false;
                    break;
                }
            }

            if (seen) {

                System.out.print(arr[i] + " ");
            }
        }

        System.out.println();
    }

    static void findDuplicates(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            boolean seen = false;

            for (int j = 0; j < n; j++) {

                if (i != j && arr[i] == arr[j]) {

                    if (j > i) {

                        seen = true;
                        break;
                    } else {
                        seen = false;
                        break;
                    }


                }
            }

            if (seen) {

                System.out.print(arr[i] + " ");
            }
        }


    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 2, 4, 3, 2, 4, 2, 4, 5};
        distinctElement(arr);
        findUnique(arr);
        findDuplicates(arr);


    }
}
