package stacks.exercises;


import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio3 {
    public void run() {
        System.out.println("\n--- Ejercicio 3.03: Extracción de los últimos k ---");
        Deque<Integer> s1 = new ArrayDeque<>();
        s1.push(1);
        s1.push(2);
        s1.push(3);
        int[] r1 = take(s1, 2);
        System.out.print("Pila [1,2,3], k=2 -> [");
        printArray(r1);
        System.out.println("] queda: " + s1);

        Deque<Integer> s2 = new ArrayDeque<>();
        s2.push(1);
        int[] r2 = take(s2, 5);
        System.out.print("Pila [1], k=5 -> [");
        printArray(r2);
        System.out.println("] queda: " + s2);

        Deque<Integer> s3 = new ArrayDeque<>();
        s3.push(1);
        int[] r3 = take(s3, 0);
        System.out.print("Pila [1], k=0 -> [");
        printArray(r3);
        System.out.println("] queda: " + s3);

        Deque<Integer> s4 = new ArrayDeque<>();
        s4.push(1);
        s4.push(2);
        s4.push(3);
        int[] r4 = take(s4, 1);
        System.out.print("Adicional Pila [1,2,3], k=1 -> [");
        printArray(r4);
        System.out.println("] queda: " + s4);
    }

    
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(arr[i]);
        }
    }

    public static int[] take(Deque<Integer> stack, int k) {
        if (k <= 0) {
            return new int[0];
        }
        int n = k;
        if (n > stack.size()) {
            n = stack.size();
        }
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = stack.pop();
        }
        return result;
    }
}