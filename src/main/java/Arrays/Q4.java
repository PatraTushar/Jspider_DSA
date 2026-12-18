package Arrays;

public class Q4 {

    static int findSecondMax(int[] arr) {

        int n = arr.length;
        int fMax = 0;
        int sMax = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] > fMax) {

                sMax = fMax;
                fMax = arr[i];
            } else if (arr[i] < fMax && arr[i] > sMax) {

                sMax = arr[i];
            }
        }

        return sMax;
    }


    static int findMin(int[] arr) {


        int n = arr.length;
        int min = arr[0];

        for (int i = 1; i < n; i++) {

            if (arr[i] < min) {

                min = arr[i];
            }

        }

        return min;
    }


    static int findSecondMin(int[] arr) {

        int n = arr.length;
        int fMin = 0;
        int sMin = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] < fMin) {

                sMin = fMin;
                fMin = arr[i];
            } else if (arr[i] > fMin && arr[i] < sMin) {

                sMin = arr[i];
            }
        }

        return sMin;
    }


    static int findEvenMax(int[] arr) {


        int max = arr[0];

        for (int ele : arr) {

            if (ele % 2 == 0) max = ele;
            break;
        }


        for (int ele : arr) {

            if (ele > max && ele % 2 == 0) {

                max = ele;
            }
        }

        return max;
    }


    public static void main(String[] args) {

        // find the second max element
        int[] arr = {10, 85, 45, 85, 49};
        System.out.println(findSecondMax(arr));

        // find min element
        int[] arr1 = {19, 39, 23, 10, 45};
        System.out.println(findMin(arr1));

        // find second min element
        int[] arr2 = {10, 30, 50, 20, 60};


        // find even max element
        int[] arr3 = {100, 300, 401, 80, 201};
        System.out.println(findEvenMax(arr3));

        // find odd min element
    }
}
