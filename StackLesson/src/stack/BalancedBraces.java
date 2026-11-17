package stack;

public class BalancedBraces {

    public static boolean isBalanced(String str) {

        LinkedListStack<Character> s = new LinkedListStack<>();

        boolean balancedSoFar = true;

        int i = 0;

        while (balancedSoFar && i < str.length()) {

            char ch = str.charAt(i);
            i++;

            if (ch == '{') {
                s.push(ch);
            }

            else if (ch == '}') {

                if (!s.isEmpty()) {
                    s.pop();
                }

                else {
                    balancedSoFar = false;
                }
            }
        }

        return balancedSoFar && s.isEmpty();
    }

    public static void main(String[] args) {

        System.out.println(isBalanced("{{}}"));
        System.out.println(isBalanced("{{}"));
        System.out.println(isBalanced("{}{}"));
        System.out.println(isBalanced("{{}}}"));
    }
}