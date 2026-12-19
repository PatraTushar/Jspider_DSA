package Arrays_Recursion;

public class Q2 {

    static void printEven(int[] arr, int i) {

        if (i == arr.length) return;

        if (arr[i] % 2 == 0) {
            System.out.println(arr[i]);
            printEven(arr, i + 1);
        } else printEven(arr, i + 1);
    }

    static int findSum(int[] arr, int i, int sum) {

        if (i == arr.length) return sum;

        sum += arr[i];
        return findSum(arr, i + 1, sum);


    }


    static int sumOfOdd(int[] arr, int i, int sum) {

        if (i == arr.length) return sum;

        if (arr[i] % 2 != 0) sum += arr[i];

        return sumOfOdd(arr, i + 1, sum);


    }

    static void printReverse(int[] arr, int i) {

        if (i == arr.length) return;

        printReverse(arr, i + 1);
        System.out.print(arr[i] + " ");

    }

    static int findMax(int[] arr, int i, int max) {

        if (i == arr.length) return max;

        if (arr[i] > max) max = arr[i];

        return findMax(arr, i + 1, max);


    }

    static int findMin(int[] arr, int i, int min) {

        if (i == arr.length) return min;

        if (arr[i] < min) min = arr[i];

        return findMin(arr, i + 1, min);


    }

    static int findOccurrence(int[] arr, int i, int count, int target) {

        if (i == arr.length) return count;

        if (arr[i] == target) count++;

        return findOccurrence(arr, i + 1, count, target);


    }

    static int findOccurrencesI(int[] arr, int i, int target) {

        if (i == arr.length) return 0;
        if (arr[i] == target) return 1 + findOccurrencesI(arr, i + 1, target);
        return findOccurrencesI(arr, i + 1, target);
    }

    static void printArrayElement(int[] arr, int i) {

        if (i == arr.length) return;

        System.out.println(arr[i]);
        printArrayElement(arr, i + 1);
        System.out.println(arr[i]);


    }


    public static void main(String[] args) {

        int[] arr = {10, 19, 40, 60, 17, 30};
        printEven(arr, 0);

        System.out.println("-----------------------------------");

        int[] arr1 = {1, 2, 3, 4, 5};
        int ans = findSum(arr1, 0, 0);
        System.out.println(ans);

        System.out.println("--------------------------------------");


        int[] arr2 = {1, 2, 4, 7, 19};
        int ans2 = sumOfOdd(arr2, 0, 0);
        System.out.println(ans2);

        System.out.println("--------------------------------------");

        int[] arr3 = {11, 22, 33, 44, 55};
        printReverse(arr3, 0);

        System.out.println();

        System.out.println("--------------------------------------");


        int[] arr4 = {10, 19, 80, 20, 40};
        System.out.println(findMax(arr4, 0, arr4[0]));

        System.out.println("----------------------------------------------");

        int[] arr5 = {21, 11, 6, 100, 45};
        System.out.println(findMin(arr5, 0, arr5[0]));

        System.out.println("----------------------------------------------");

        int[] arr6 = {1, 2, 3, 9, 3, 8, 6, 3, 2};
        System.out.println(findOccurrence(arr6, 0, 0, 3));
        System.out.println(findOccurrencesI(arr6, 0, 2));

        System.out.println("----------------------------------------------");

        int[] arr7 = {19, 29, 39, 49, 59};
        printArrayElement(arr7, 0);


    }
}
