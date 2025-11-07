public class App {
    public static void main(String[] args) throws Exception {
        //Test cases
        String palindrome = "racecar";
        String notPalindrome = "wrong";
        String[] palindromeArray = {"racecar", "wow", "bob"};
        String[] notPalindromeArray = {"wrong", "wow", "bob"};

        System.out.println(isPalindrome(palindrome));
        System.out.println(isPalindrome(notPalindrome));
        System.out.println(isPalindromeArray(palindromeArray));
        System.out.println(isPalindromeArray(notPalindromeArray));
    }


    /*When given a string:
     * If string is a palindrome: output true
     * If string is not a palindrome: output false
     */
    public static boolean isPalindrome(String str) {
        if(str.equals(reverseString(str))) {
            return true;
        }
        return false;
    }

    /*When given an array of strings: 
     * If all strings are palindromes: output true
     * If at least one string is not a palindrome: output false
    */

    public static boolean isPalindromeArray(String[] arr) {
        boolean allPalindrome = true;
        for (int i = 0; i<arr.length-1; i++) {
            if(!arr[i].equals(reverseString(arr[i]))) {
                allPalindrome = false;
            }

        }
        return allPalindrome;
    }

    /* A helper method that:
     * Takes in a string as input
     * Outputs the reverse of that string
     *  example: apple -> elppa
     */
    public static String reverseString(String str) {
        String reverse = "";
        for (int i = str.length()-1; i>=0; i--) {
            reverse += str.charAt(i);
        }
        return reverse;
    }

}
