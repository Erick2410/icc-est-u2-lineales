package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo1 {
    public void run() {
        System.out.println("\n--- Demo 1: Validación de delimitadores ---");
        System.out.println("([]) -> " + validar("([])"));
        System.out.println("([)] -> " + validar("([)]"));
        System.out.println("vacía -> " + validar(""));
        System.out.println("( -> " + validar("("));
        System.out.println(") -> " + validar(")"));
        System.out.println("a{b[c]} -> " + validar("a{b[c]}"));
        System.out.println("Adicional ((())) -> " + validar("((()))"));
    }

    public static boolean validar(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        String open = "([{";
        String close = ")]}";
        for (char c : text.toCharArray()) {
            if (open.indexOf(c) >= 0) {
                stack.push(c);
            } else if (close.indexOf(c) >= 0) {
                if (stack.isEmpty()) {
                    return false;
                }
                char top = stack.pop();
                if (c == ')' && top != '(') {
                    return false;
                }
                if (c == ']' && top != '[') {
                    return false;
                }
                if (c == '}' && top != '{') {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}

