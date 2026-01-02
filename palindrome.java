public boolean palindrome(int i, String s) {
    if (i >= s.length() / 2) return true;

    if (s.charAt(i) != s.charAt(s.length() - i - 1)) return false;

    return palindrome(i + 1, s);
}

or 
public class Palindrome {
    public static void main(String[] args) {
        String s = "madam";
        String rev = "";

        for (int i = s.length() - 1; i >= 0; i--) {
            rev += s.charAt(i);
        }

        if (s.equals(rev)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
