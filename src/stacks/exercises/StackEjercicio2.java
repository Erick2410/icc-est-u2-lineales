package stacks.exercises;



import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {
    public void run() {
        System.out.println("\n--- Ejercicio 3.02: Inversión de caracteres ---");
        System.out.println("Java -> " + reverse("Java"));
        System.out.println("a b -> " + reverse("a b"));
        System.out.println("vacía -> " + reverse(""));
        System.out.println("Adicional Hola Mundo -> " + reverse("Hola Mundo"));
    }

    public static String reverse(String text) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : text.toCharArray()) {
            stack.push(c);
        }
        String result = "";
        while (!stack.isEmpty()) {
            result = result + stack.pop();
        }
        return result;
    }
}
