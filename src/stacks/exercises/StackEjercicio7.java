package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio7 {
    public void run() {
        System.out.println("\n--- Ejercicio 3.07: Eliminación de un valor ---");
        Deque<Integer> s1 = new ArrayDeque<>();
        s1.push(2);
        s1.push(4);
        s1.push(2);
        s1.push(7);
        int c1 = remove(s1, 2);
        System.out.println("Eliminar 2 en [2,4,2,7] -> eliminados: " + c1 + " | queda: " + s1);

        Deque<Integer> s2 = new ArrayDeque<>();
        s2.push(1);
        s2.push(3);
        int c2 = remove(s2, 8);
        System.out.println("Eliminar 8 en [1,3] -> eliminados: " + c2 + " | queda: " + s2);

        Deque<Integer> s3 = new ArrayDeque<>();
        s3.push(5);
        s3.push(5);
        int c3 = remove(s3, 5);
        System.out.println("Eliminar 5 en [5,5] -> eliminados: " + c3 + " | queda: " + s3);

        Deque<Integer> s4 = new ArrayDeque<>();
        s4.push(1);
        s4.push(2);
        s4.push(1);
        int c4 = remove(s4, 1);
        System.out.println("Adicional Eliminar 1 en [1,2,1] -> eliminados: " + c4 + " | queda: " + s4);
    }

    public static int remove(Deque<Integer> stack, int target) {
        Deque<Integer> aux = new ArrayDeque<>();
        int count = 0;
        while (!stack.isEmpty()) {
            int v = stack.pop();
            if (v == target) {
                count++;
            } else {
                aux.push(v);
            }
        }
        while (!aux.isEmpty()) {
            stack.push(aux.pop());
        }
        return count;
    }
}

