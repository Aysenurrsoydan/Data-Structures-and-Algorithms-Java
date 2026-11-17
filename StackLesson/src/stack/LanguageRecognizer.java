package stack;

public class LanguageRecognizer {

    public static boolean isInLanguage(String str) {

        LinkedListStack<Character> stack = new LinkedListStack<>();

        int i = 0;
        boolean inLanguage = true;

        while (i < str.length() && str.charAt(i) != '$') {
            stack.push(str.charAt(i));
            i++;
        }

        if (i == str.length()) {
            return false;
        }

        i++;

        while (inLanguage && i < str.length()) {

            if (stack.isEmpty()) {
                inLanguage = false;
            }
            else if (stack.pop() == str.charAt(i)) {
                i++;
            }
            else {
                inLanguage = false;
            }
        }

        return inLanguage && stack.isEmpty();
    }

    public static void main(String[] args) {

        System.out.println(isInLanguage("abc$cba"));
        System.out.println(isInLanguage("a$a"));
        System.out.println(isInLanguage("$"));
        System.out.println(isInLanguage("abc$abc"));
        System.out.println(isInLanguage("a$b"));
        System.out.println(isInLanguage("a$"));
    }
}