package stacks.exercises;



import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio1 {
    public void run() {
        System.out.println("\n--- Ejercicio 3.01: Registro de números ---");
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(4);
        stack.push(7);
        if (stack.isEmpty()) {
            System.out.println("peek: Pila vacía");
        } else {
            System.out.println("peek: " + stack.peek());
        }
        if (stack.isEmpty()) {
            System.out.println("pop: Pila vacía");
        } else {
            System.out.println("pop: " + stack.pop());
        }
        System.out.println("size: " + stack.size());
        Deque<Integer> vacia = new ArrayDeque<>();
        if (vacia.isEmpty()) {
            System.out.println("pop vacía: Pila vacía");
        } else {
            System.out.println("pop vacía: " + vacia.pop());
        }
        if (vacia.isEmpty()) {
            System.out.println("peek vacía: Pila vacía");
        } else {
            System.out.println("peek vacía: " + vacia.peek());
        }
        stack.push(10);
        stack.push(20);
        System.out.println("Adicional push 10,20 -> peek: " + stack.peek() + ", size: " + stack.size());
    }
}
