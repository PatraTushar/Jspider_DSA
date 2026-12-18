package Arrays;

public class Q3 {


    static int findMax(int[] arr) {

        int n = arr.length;
        int max = arr[0];

        for (int i = 1; i < n; i++) {

            if (n <= 0) {

                System.out.println(" Array is empty ");
            } else {

                if (arr[i] > max) max = arr[i];

            }


        }

        return max;
    }

    public static void main(String[] args) {

        int[] arr = {10, 4, 39, 20, 60};

    }
}
