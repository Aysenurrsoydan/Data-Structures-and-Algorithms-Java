package stack;

public class BinaryConverter {

    public static String toBinary(int n) {

        if (n == 0) {
            return "0";
        }

        LinkedListStack<Integer> stack =
                new LinkedListStack<>();

        while (n > 0) {

            int remainder = n % 2;

            stack.push(remainder);

            n = n / 2;
        }

        String result = "";

        while (!stack.isEmpty()) {

            result += stack.pop();
        }

        return result;
    }

    public static void main(String[] args) {

        System.out.println(toBinary(13));
        System.out.println(toBinary(233));
    }
}