package stack;

public class DisplayBackward {

    public static void displayBackward(String str) {

        LinkedListStack<Character> s = new LinkedListStack<>();

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            s.push(c);
        }

        while (!s.isEmpty()) {
            char c = s.pop();
            System.out.print(c);
        }
    }

    public static void main(String[] args) {

        String word = "HELLO";

        displayBackward(word);
    }
}