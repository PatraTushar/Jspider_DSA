package Two_Pointer;

public class Q12 {

    static int checkTarget(int[] arr, int target) {

        int n = arr.length;
        int index = -1;

        for (int i = 0; i < n; i++) {

            if (arr[i] == target) {

                index = i;
                break;
            }
        }


        return index;
    }

    public static void main(String[] args) {

        int[] arr = {3, 7, 12, 57, 34, 98};
        int target = 57;
        int index = checkTarget(arr, target);

        if (index != -1) System.out.println(" element is present at index " + index);
        else System.out.println(target + " is not present in the array ");


    }
}
