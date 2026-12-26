package Two_Pointer;

public class Q11 {

    static void checkTarget(int[] arr, int target) {

        int n = arr.length;
        boolean isPresent = false;


        for (int i = 0; i < n; i++) {

            if (arr[i] == target) {

                isPresent = true;
                break;

            }
        }

        if (isPresent) System.out.println(" Target element is present in the array i.e : "+target);
        else System.out.println(" Target element is not present in the array ");



    }

    public static void main(String[] args) {

        int[] arr={2,5,3,7,9};
        int target=9;
       checkTarget(arr,target);

    }
}
