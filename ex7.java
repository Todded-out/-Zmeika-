public class ex7 {
    public static void main(String[] args) {

    }
    /**
     * Checks if given <code>text</code> is a palindrome.
     *
     * @param text any string
     * @return <code>true</code> when <code>text</code> is a palindrome, <code>false</code> otherwise
     */
    public static boolean isPalindrome(String text) {

//        String cleared = text.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
//        String revers = new StringBuilder(cleared).reverse().toString();
//
//
//        return cleared.equals(revers); // your implementation here

        int left = 0;
        int right = text.length() - 1;

        while (left < right) {

            char leftChar = text.charAt(left);
            char rightChar = text.charAt(right);

            if (!Character.isLetterOrDigit(leftChar)) {
                left++;
                continue;
            }

            if (!Character.isLetterOrDigit(rightChar)) {
                right--;
                continue;
            }

            leftChar = Character.toLowerCase(leftChar);
            rightChar = Character.toLowerCase(rightChar);

            if (leftChar != rightChar) {
                return false;
            }

            left++;
            right--;

        }

        return true;
    }
}
