package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio6 {
    public void run() {
        System.out.println("\n--- Ejercicio 3.06: Copia independiente ---");
        Deque<Integer> original = new ArrayDeque<>();
        original.push(1);
        original.push(2);
        original.push(3);
        Deque<Integer> copia = copy(original);
        System.out.println("Original: " + original + " | Copia: " + copia);
        copia.pop();
        System.out.println("Después de pop en copia -> Original: " + original + " | Copia: " + copia);

        Deque<Integer> vacia = new ArrayDeque<>();
        System.out.println("Vacía -> Original: " + vacia + " | Copia: " + copy(vacia));

        Deque<Integer> dup = new ArrayDeque<>();
        dup.push(5);
        dup.push(5);
        System.out.println("Adicional [5,5] -> Original: " + dup + " | Copia: " + copy(dup));
    }

    
    public static Deque<Integer> copy(Deque<Integer> original) {
        Deque<Integer> aux = new ArrayDeque<>();
        Deque<Integer> copia = new ArrayDeque<>();
        while (!original.isEmpty()) {
            aux.push(original.pop());
        }
        while (!aux.isEmpty()) {
            int v = aux.pop();
            original.push(v);
            copia.push(v);
        }
        return copia;
    }
}