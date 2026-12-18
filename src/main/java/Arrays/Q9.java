package Arrays;

public class Q9 {

    static void distinctOddValues(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 != 0) {

                boolean flag = true;

                for (int j = 0; j < i; j++) {

                    if (arr[i] == arr[j]) {
                        flag = false;
                        break;
                    }
                }

                if (flag) {
                    System.out.print(arr[i] + " ");
                }
            }


        }

        System.out.println();

    }

    static void duplicateEvenValues(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 == 0) {

                boolean flag = false;

                for (int j = 0; j < i; j++) {

                    if (arr[i] == arr[j]) {

                        flag = true;
                        break;

                    }

                }

                if (flag) {
                    System.out.print(arr[i] + " ");
                }
            }
        }

        System.out.println();
    }

    static void uniquePrime(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            boolean flag = true;

            if (isPrime(arr[i])) {

                for (int j = 0; j < n; j++) {

                    if (i != j && arr[i] == arr[j]) {
                        flag = false;
                        break;
                    }
                }

                if (flag) {
                    System.out.print(arr[i] + " ");
                }
            }


        }

        System.out.println();

    }

    static boolean isPrime(int num) {

        if (num < 2) return false;

        for (int i = 2; i * i <= num; i++) {

            if (num % i == 0) return false;
        }

        return true;
    }


    public static void main(String[] args) {

        int[] arr = {2, 3, 5, 3, 7, 5, 8, 9};
        distinctOddValues(arr);
        int[] arr1 = {1, 2, 4, 3, 2, 8, 7, 4};
        duplicateEvenValues(arr1);
        int[] arr2 = {2, 3, 5, 3, 7, 5, 11, 4};
        uniquePrime(arr2);

    }
}
