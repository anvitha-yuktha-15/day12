public class Code8 {
    public static void main(String[] args) {
        String s = "Was it a car or a cat I saw";
        s = s.replaceAll("\\s+", "").toLowerCase();

        int left = 0, right = s.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println(isPalindrome ? "Palindrome" : "Not Palindrome");
    }
}
