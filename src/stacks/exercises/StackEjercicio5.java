package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio5 {
    public void run() {
        System.out.println("\n--- Ejercicio 3.05: Decimal a binario ---");
        System.out.println("13 -> " + toBinary(13));
        System.out.println("8 -> " + toBinary(8));
        System.out.println("0 -> " + toBinary(0));
        System.out.println("Adicional 25 -> " + toBinary(25));
    }

    
    public static String toBinary(int n) {
        if (n == 0) {
            return "0";
        }
        Deque<Integer> stack = new ArrayDeque<>();
        while (n > 0) {
            stack.push(n % 2);
            n = n / 2;
        }
        String result = "";
        while (!stack.isEmpty()) {
            result = result + stack.pop();
        }
        return result;
    }
}