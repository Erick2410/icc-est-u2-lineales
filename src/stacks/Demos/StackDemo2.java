package stacks.demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo2 {
    public void run() {
        System.out.println("\n--- Demo 2: Inversión del orden de palabras ---");
        System.out.println("Java usa pilas -> " + reverse("Java usa pilas"));
        System.out.println("uno dos tres -> " + reverse("uno dos tres"));
        System.out.println("uno dos -> " + reverse("uno dos"));
        System.out.println("Java -> " + reverse("Java"));
        System.out.println("vacía -> " + reverse(""));
        System.out.println("solo espacios -> " + reverse("   "));
        System.out.println("Adicional hola   mundo   cruel -> " + reverse("hola   mundo   cruel"));
    }

    static String reverse(String text) {
        Deque<String> stack = new ArrayDeque<>();
        String word = "";
        for (char c : text.toCharArray()) {
            if (c == ' ') {
                if (word.length() > 0) {
                    stack.push(word);
                    word = "";
                }
            } else {
                word = word + c;
            }
        }
        if (word.length() > 0) {
            stack.push(word);
        }
        String result = "";
        while (!stack.isEmpty()) {
            if (result.length() > 0) {
                result = result + " ";
            }
            result = result + stack.pop();
        }
        return result;
    }
}
