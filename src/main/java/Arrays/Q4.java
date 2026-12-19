
package Arrays;

public class Q4 {

    // Find second maximum (distinct)
    static int findSecondMax(int[] arr) {

        int fMax = arr[0];
        int sMax = 0;
        boolean found = false;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > fMax) {

                sMax = fMax;
                fMax = arr[i];
                found = true;

            } else if (arr[i] < fMax && (!found || arr[i] > sMax)) {

                sMax = arr[i];
                found = true;
            }
        }

        return found ? sMax : -1;
    }

    // Find minimum
    static int findMin(int[] arr) {

        int min = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        return min;
    }

    // Find second minimum (distinct)
    static int findSecondMin(int[] arr) {

        int fMin = arr[0];
        int sMin = 0;
        boolean found = false;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] < fMin) {

                sMin = fMin;
                fMin = arr[i];
                found = true;

            } else if (arr[i] > fMin && (!found || arr[i] < sMin)) {

                sMin = arr[i];
                found = true;
            }
        }

        return found ? sMin : -1;
    }

    // Find maximum even element
    static int findEvenMax(int[] arr) {

        int max = 0;
        boolean found = false;

        for (int ele : arr) {

            if (ele % 2 == 0 && (!found || ele > max)) {

                max = ele;
                found = true;
            }
        }

        return found ? max : -1;
    }

    public static void main(String[] args) {

        int[] arr = {10, 85, 45, 85, 49};
        System.out.println(findSecondMax(arr)); // 49

        int[] arr1 = {19, 39, 23, 10, 45};
        System.out.println(findMin(arr1)); // 10

        int[] arr2 = {10, 30, 50, 20, 60};
        System.out.println(findSecondMin(arr2)); // 20

        int[] arr3 = {100, 300, 401, 80, 201};
        System.out.println(findEvenMax(arr3)); // 300
    }
}
