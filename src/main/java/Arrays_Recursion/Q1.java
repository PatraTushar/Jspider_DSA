package Arrays_Recursion;

public class Q1 {

    static void print(int[] arr, int i) {

        if (i == arr.length) return;

        System.out.println(arr[i]);
        print(arr, i + 1);

    }

    public static void main(String[] args) {

        int[] arr={1,2,3,4,5};
        print(arr,0);

    }
}
