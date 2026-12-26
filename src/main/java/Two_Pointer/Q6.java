package Two_Pointer;

public class Q6 {

    static void func(int[] arr, int k) {

        int n = arr.length;
        for (int f = 0, l = f + k; l <= n; f++, l++) {

            for (int j = f; j < l; j++) {

                System.out.print(arr[j] + " ");
            }

            System.out.println();
        }
    }


    static void printKSubArray(int[] arr, int k) {

        int n = arr.length;

        for (int i = 0; i < n - k + 1; i++) {

            for (int j = i; j <= n - k + i; j++) {

                System.out.print(arr[j] + " ");
            }

            System.out.println();
        }
    }


    static void sumOfSubarrayOfSizeK(int[] arr, int k) {

        int n = arr.length;

        for (int i = 0; i < n - k + 1; i++) {

            int sum = 0;

            for (int j = i; j <= n - k + i; j++) {

                sum += arr[j];
            }

            System.out.print(sum + " ");
        }
    }

    static void sumOfSubArrayOfSizeKI(int[] arr, int k) {

        int n = arr.length;

        int left = 0;
        int sum = 0;


        for (int right = 0; right < n; right++) {

            sum += arr[right];

            if (right - left + 1 == k) {

                System.out.print(sum + " ");
                sum -= arr[left];
                left++;

            }


        }
    }


    static int findMaxSumFromTheWindow(int[] arr, int k) {

        int n = arr.length;
        int sum = 0;
        int max = Integer.MIN_VALUE;
        int left = 0;
        for (int right = 0; right < n; right++) {

            sum += arr[right];

            if (right - left + 1 == k) {

                max = Math.max(sum, max);
                sum -= arr[left];
                left++;

            }


        }

        return max;
    }


    public static int findMaxInWindowI(int[] arr, int k) {

        int n = arr.length;
        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum += arr[i];

        }

        int max = sum;

        for (int f = 1, l = f + k; l <= n; f++, l++) {

            sum -= arr[f - 1];
            sum += arr[l - 1];

            if (sum > max) max = sum;
        }

        return max;
    }

    static boolean isVowel(char ch) {

        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U';
    }


    static int maxCountVowelsInSubstring(String s, int k) {

        int n = s.length();

        int left = 0;
        int count = 0;
        int max = 0;

        for (int right = 0; right < n; right++) {

            char ch = s.charAt(right);
            if (isVowel(ch)) count++;

            if (right - left + 1 == k) {

                max = Math.max(max, count);

                if (isVowel(s.charAt(left))) count--;
                left++;


            }
        }

        return max;
    }


    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        // printKSubArray(arr, 3);
        // sumOfSubarrayOfSizeK(arr, 3);
        sumOfSubArrayOfSizeKI(arr, 3);
        System.out.println();
        System.out.println(findMaxSumFromTheWindow(arr, 3));
        String s = "india";
        System.out.println(maxCountVowelsInSubstring(s,3));


    }
}
