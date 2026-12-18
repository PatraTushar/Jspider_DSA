package Arrays;

public class basics {

    static void printEven(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            if (arr[i] % 2 == 0) {

                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();

    }


    static boolean isPrime(int num) {

        if (num <= 1) return false;


        for (int i = 2; i * i <= num; i++) {

            if (num % i == 0) return false;
        }

        return true;
    }

    static void printPrime(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            if (isPrime(arr[i])) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();

    }


    static void printOddIndex(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            if (i % 2 != 0) {

                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
    }


    static void printCompositeIndex(int[] arr) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {

            if (isComposite(i)) {

                System.out.print(arr[i] + " ");
            }
        }

        System.out.println();
    }


    static boolean isComposite(int num) {

        if (num < 4) return false;

        for (int i = 2; i * i <= num; i++) {

            if (num % i == 0) return true;

        }

        return false;
    }


    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        printEven(arr);
        printPrime(arr);
        printCompositeIndex(arr);
        printOddIndex(arr);
    }
}
