package phase_two;

public class ValidPalindrome {
    public static void main(String[] args) {
        String str1 = "A man, a plan, a canal: Panama";
        String str2 = "race a car";
        System.out.println(checkPalindrome(str1));
        System.out.println(checkPalindrome(str2));
    }

    static boolean checkPalindrome(String str) {

        String strLower = str.toLowerCase();
        int i = 0;
        int j = strLower.length() - 1;
        while (i < j) {
            char start = strLower.charAt(i);
            char end = strLower.charAt(j);
            if (Character.isLetterOrDigit(start))
                start = strLower.charAt(i);
            else
                i++;
            if (Character.isLetterOrDigit(end))
                end = strLower.charAt(i);
            else
                j--;
            if (start != end)
                return false;
            i++;
            j--;
        }
        return true;
    }
}