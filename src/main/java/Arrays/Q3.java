package Arrays;

public class Q3 {


    static int findMax(int[] arr) {

        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return max;
    }
    public static void main(String[] args) {

        int[] arr = {10, 4, 39, 20, 60};
        System.out.println(findMax(arr));

    }
}
