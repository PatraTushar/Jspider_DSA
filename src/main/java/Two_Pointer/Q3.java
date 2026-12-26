package Two_Pointer;

public class Q3 {

    static boolean palindromeSting(String s) {

        int n = s.length();

        int left = 0;
        int right = n - 1;

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) return false;

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {

        String s="abccba";
        System.out.println(palindromeSting(s));


    }
}
