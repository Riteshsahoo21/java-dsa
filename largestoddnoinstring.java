public class largestoddnoinstring{
    public static void main(String[] args) {
        String s = "5347";
        String maxOdd = "";

        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {
                String sub = s.substring(i, j);
                char lastChar = sub.charAt(sub.length() - 1);

                if ((lastChar - '0') % 2 == 1) { // odd check
                    if (maxOdd.equals("") || sub.compareTo(maxOdd) > 0) {
                        maxOdd = sub;
                    }
                }
            }
        }
        System.out.println(maxOdd);
    }
}
