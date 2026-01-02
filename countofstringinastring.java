public class CountUsingReplace {
    public static void main(String[] args) {
        String text = "java is fun, java is powerful";
        String word = "java";

        int originalLength = text.length();
        int newLength = text.replace(word, "").length();

        int count = (originalLength - newLength) / word.length();

        if (count > 0) {
            System.out.println("Present");
            System.out.println("Count: " + count);
        } else {
            System.out.println("Not Present");
        }
    }
}
