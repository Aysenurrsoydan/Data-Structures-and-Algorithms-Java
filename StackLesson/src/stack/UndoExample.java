package stack;

public class UndoExample {

    public static String readAndCorrect(String str) {

        LinkedListStack<Character> s = new LinkedListStack<>();

        for (int i = 0; i < str.length(); i++) {

            char c = str.charAt(i);

            if (c != '←') {
                s.push(c);
            }
            else if (!s.isEmpty()) {
                s.pop();
            }
        }

        StringBuilder result = new StringBuilder();

        while (!s.isEmpty()) {
            result.append(s.pop());
        }

        return result.reverse().toString();
    }

    public static void main(String[] args) {

        String text = "abcd←←fg←";

        System.out.println(readAndCorrect(text));
    }
}