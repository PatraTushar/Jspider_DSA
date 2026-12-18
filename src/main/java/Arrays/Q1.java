package Arrays;

public class Q1 {

    static int findSum(int[] arr) {

        int n = arr.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {

            sum += arr[i];

        }

        return sum;
    }

    static int productOfOddValues(int[] arr) {

        int n = arr.length;
        int product = 1;

        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 != 0) {
                product *= arr[i];
            }
        }

        return product;
    }

    public static void main(String[] args) {

        int[] arr = {2, 5, 7, 10, 9};
        System.out.println(findSum(arr));
        System.out.println(productOfOddValues(arr));


    }
}
