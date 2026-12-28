package DynamicImplementation;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class DynamicArray {

    public static int[] insertLast(int[] arr, int ele) {

        int n = arr.length;
        int[] newArray = new int[n + 1];
        int length = newArray.length;

        for (int i = 0; i < n; i++) {

            newArray[i] = arr[i];
        }

        newArray[length - 1] = ele;

        return newArray;
    }


    public static int[] insertAtFirst(int[] arr, int ele) {

        int n = arr.length;
        int[] res = new int[n + 1];
        int length = res.length;

        res[0] = ele;

        for (int i = 1; i < length; i++) {

            res[i] = arr[i - 1];
        }

        return res;


    }


    public static int[] insertAt(int[] arr, int index, int ele) {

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

                res[i] = arr[i - m];
            }
        }

        return res;

    }

    static int[] deleteLast(int[] arr) {


        int n = arr.length;

        if (n == 0) throw new NoSuchElementException(" Array is empty ");
        if (n == 1) return new int[1];


        int[] res = new int[n - 1];

        for (int i = 0; i < n - 1; i++) {

            res[i] = arr[i];
        }

        return res;
    }


    static int[] deleteFirst(int[] arr) {

        int n = arr.length;

        int[] res = new int[n - 1];

        for (int i = 1; i < n; i++) {

            res[i - 1] = arr[i];

        }

        return res;


    }

    static int[] deleteAt(int[] arr, int index) {

        int n = arr.length;

        if (index < 0 || index >= n) throw new ArrayIndexOutOfBoundsException();

        if (n == 0) throw new NoSuchElementException("Array is empty ");


        int[] res = new int[n - 1];
        int length = res.length;

        for (int i = 0; i < length; i++) {

            if (i < index) {

                res[i] = arr[i];
            } else {

                res[i] = arr[i + 1];
            }
        }

        return res;
    }


    static int[] deleteElement(int[] arr, int element) {

        int n = arr.length;
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == element) count++;
        }

        int p = 0;
        int[] res = new int[n - count];

        for (int i = 0; i < n; i++) {

            if (arr[i] != element) {

                res[p++] = arr[i];
            }
        }

        return res;

    }

//    static int[] deleteAll(int[] arr, int element) {
//
//
//    }

    static int[] clear() {
        return new int[0];
    }


    public static int[] updateLast(int[] arr, int ele) {

        int n = arr.length;

        if (n == 0) throw new NoSuchElementException(" Array is empty ");

        arr[n - 1] = ele;

        return arr;
    }


    public static int[] updateFirst(int[] arr, int ele) {

        int n = arr.length;
        if (n == 0) throw new NoSuchElementException();

        arr[0] = ele;
        return arr;
    }


    static int[] updateAt(int[] arr, int index, int element) {

        int n = arr.length;

        if (index < 0 || index >= n) throw new ArrayIndexOutOfBoundsException();

        arr[index] = element;

        return arr;

    }


    static int[] updateElement(int[] arr, int oldElement, int newElement) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            if (arr[i] == oldElement) {

                arr[i] = newElement;
            }
        }

        return arr;

    }


    static boolean search(int[] arr, int ele) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            if (arr[i] == ele) return true;
        }

        return false;
    }

    static int firstOccurrence(int[] arr, int ele) {

        int n = arr.length;
        int idx = -1;

        for (int i = 0; i < n; i++) {

            if (arr[i] == ele) {

                idx = i;
                break;
            }
        }

        return idx;
    }


    static int lastOccurrence(int[] arr, int ele) {

        int n = arr.length;
        int idx = -1;

        for (int i = 0; i < n; i++) {

            if (arr[i] == ele) idx = i;


        }

        return idx;
    }


    public static void main(String[] args) {


        int[] arr = {10, 20, 30, 40};

        arr = insertLast(arr, 100);
        System.out.println(Arrays.toString(arr));

        arr = insertAtFirst(arr, 200);
        arr = insertAtFirst(arr, 1000);
        System.out.println(Arrays.toString(arr));

        arr = insertAt(arr, 3, 500);
        System.out.println(Arrays.toString(arr));

        int[] elementToInsert = {31, 41, 51};
        arr = insertAll(arr, elementToInsert);
        System.out.println(Arrays.toString(arr));


        int[] elementToInsertAtIndex = {141, 241};
        arr = insertAllAt(arr, elementToInsertAtIndex, 2);
        System.out.println(Arrays.toString(arr));

        arr = deleteLast(arr);
        System.out.println(Arrays.toString(arr));

        arr = deleteFirst(arr);
        System.out.println(Arrays.toString(arr));

        arr = deleteAt(arr, 4);
        System.out.println(Arrays.toString(arr));

        arr = insertAt(arr, 3, 241);
        arr = insertAt(arr, 7, 241);
        System.out.println(Arrays.toString(arr));

        arr = deleteElement(arr, 241);
        System.out.println(Arrays.toString(arr));

//        arr=clear();
//        System.out.println(Arrays.toString(arr));

         updateLast(arr, 1001);
        System.out.println(Arrays.toString(arr));

         updateFirst(arr, 2001);
        System.out.println(Arrays.toString(arr));

        updateAt(arr, 6, 4949);
        System.out.println(Arrays.toString(arr));

        updateElement(arr, 141, 3928);
        System.out.println(Arrays.toString(arr));

        arr=insertAt(arr,3,45);
        System.out.println(Arrays.toString(arr));

        arr=insertAt(arr,7,45);
        System.out.println(Arrays.toString(arr));

        System.out.println(search(arr,45));

        System.out.println(firstOccurrence(arr,45));
        System.out.println(lastOccurrence(arr,45));


    }
}
