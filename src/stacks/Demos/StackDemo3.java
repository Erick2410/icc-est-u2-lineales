package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo3 {
    public void run() {
        System.out.println("\n--- Demo 3: Evaluación de expresiones posfijas ---");
        System.out.println("8 3 - 2 * -> " + evaluate("8 3 - 2 *"));
        System.out.println("7 2 / -> " + evaluate("7 2 /"));
        System.out.println("-4 2 * -> " + evaluate("-4 2 *"));
        System.out.println("5 -> " + evaluate("5"));
        System.out.println("Adicional 10 2 3 + * -> " + evaluate("10 2 3 + *"));
        System.out.println("2 + -> " + evaluate("2 +"));
        System.out.println("2 3 -> " + evaluate("2 3"));
        System.out.println("4 0 / -> " + evaluate("4 0 /"));
    }

    static int evaluate(String expression) {
        if (expression.length() == 0) {
            System.out.println("Error: Expresión vacía");
            return 0;
        }
        Deque<Integer> stack = new ArrayDeque<>();
        String token = "";
        for (int i = 0; i <= expression.length(); i++) {
            char c = ' ';
            if (i < expression.length()) {
                c = expression.charAt(i);
            }
            if (c == ' ' || i == expression.length()) {
                if (token.length() > 0) {
                    if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                        if (stack.size() < 2) {
                            System.out.println("Error: Operandos insuficientes");
                            return 0;
                        }
                        int right = stack.pop();
                        int left = stack.pop();
                        int result = 0;
                        if (token.equals("+")) {
                            result = left + right;
                        } else if (token.equals("-")) {
                            result = left - right;
                        } else if (token.equals("*")) {
                            result = left * right;
                        } else {
                            if (right == 0) {
                                System.out.println("Error: División por cero");
                                return 0;
                            }
                            result = left / right;
                        }
                        stack.push(result);
                    } else {
                        stack.push(Integer.parseInt(token));
                    }
                    token = "";
                }
            } else {
                token = token + c;
            }
        }
        if (stack.size() != 1) {
            System.out.println("Error: Operandos sobrantes");
            return 0;
        }
        return stack.pop();
    }
}
