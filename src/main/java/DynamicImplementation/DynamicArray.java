package DynamicImplementation;

import java.util.Arrays;

public class DynamicArray {

    public int[] insertLast(int[] arr, int ele) {

        int n = arr.length;
        int[] newArray = new int[n + 1];
        int length = newArray.length;

        for (int i = 0; i < n; i++) {

            newArray[i] = arr[i];
        }

        newArray[length - 1] = ele;

        return newArray;
    }


    public int[] insertAtFirst(int[] arr, int ele) {

        int n = arr.length;
        int[] res = new int[n + 1];
        int length = res.length;

        res[0] = ele;

        for (int i = 1; i < length; i++) {

            res[i] = arr[i - 1];
        }

        return res;


    }


    public int[] insertAt(int[] arr, int index, int ele) {

        if (index < 0 || index == arr.length) throw new ArrayIndexOutOfBoundsException();

        int n = arr.length;
        int[] res = new int[n + 1];
        int length = res.length;


        for (int i = 0; i < length; i++) {

            if (i < index) {

                res[i] = arr[i];

            } else if (i == index) res[i] = ele;

            else {

                res[i] = arr[i - 1];
            }


        }

        return res;


    }


    static int[] insertAll(int[] arr, int[] elementToInsert) {

        int n = arr.length;
        int m = elementToInsert.length;

        int[] res = new int[n + m];
        int length = res.length;

        for (int i = 0; i < length; i++) {

            if (i < n) {

                res[i] = arr[i];
            } else {

                res[i] = elementToInsert[i - n];
            }
        }

        return res;

    }


    static int[] insertAllAt(int[] arr, int[] element, int index) {

        if (index < 0) throw new ArrayIndexOutOfBoundsException();

        int n = arr.length;
        int m = element.length;

        int[] res = new int[n + m];
        int length = res.length;

        for (int i = 0; i < length; i++) {

            if (i < index) {

                res[i] = arr[i];
            } else if (i < (length - n + index)) {

                res[i] = element[i - index];
            } else {

                res[i] =arr[i - m];
            }
        }

        return res;

    }

    public static void main(String[] args) {

        DynamicArray d = new DynamicArray();

        int[] arr = {10, 20, 30, 40};

        arr = d.insertLast(arr, 100);
        System.out.println(Arrays.toString(arr));

        arr = d.insertAtFirst(arr, 200);
        arr = d.insertAtFirst(arr, 1000);
        System.out.println(Arrays.toString(arr));

        arr = d.insertAt(arr, 3, 500);
        System.out.println(Arrays.toString(arr));

        int[] elementToInsert = {31, 41, 51};
        arr = insertAll(arr, elementToInsert);
        System.out.println(Arrays.toString(arr));


        int[] elementToInsertAtIndex={141,241};
        arr=insertAllAt(arr,elementToInsertAtIndex,2);
        System.out.println(Arrays.toString(arr));


    }
}
