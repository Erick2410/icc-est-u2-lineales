package stacks;

import java.util.Stack;

import models.Persona;

public class StacksEjemplos {
    
    public StacksEjemplos(){
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
    }

   private void runEjemplo4() {
        System.out.println("E4 -> Validador");
        String c = "(()[])";
        Stack<Character> s = new Stack<>();
        for (char ch : c.toCharArray()) {
            if (ch == '(' || ch == '[') {
                s.push(ch);
            }
            if (ch == ')' || ch == ']') {
                if (s.isEmpty()) {
                    System.out.println("Resultado -> false");
                    return;
                }
                char u = s.pop();
                if (ch == ')' && u != '(') {
                    System.out.println("Resultado -> false");
                    return;
                }
                if (ch == ']' && u != '[') {
                    System.out.println("Resultado -> false");
                    return;
                }
            }
        }
        System.out.println("Resultado -> " + s.isEmpty());
    }

    private void runEjemplo3() {
        System.out.println("E3 ->  Stack de objetos");

        Stack<Persona> stack = new Stack<>();

        stack.push(new Persona(1, "Juan", 20));
        stack.push(new Persona(1, "Maria", 22));
        stack.push(new Persona(1, "Ana", 24));
        stack.push(new Persona(1, "Pedro", 25));
        stack.push(new Persona(1, "Juan", 30));

        System.out.println("pila\t" + stack);  // toda la lista
        Persona p = stack.pop();  // saca a juan y lo guarda
        stack.pop();  // saca a pedro
        System.out.println(stack.pop());  // saca a ana, pero la imprime
        Persona p2 = stack.peek();  // muestra a maria
        stack.push(p); // agrega a juan
        System.out.println("Tamanio\t" + stack.size());  // muestra el tamaño que quedo de resultado = 3

    }

    private void runEjemplo2() {
        System.out.println("Ejemplo 2 -> Stack");
        Stack<Integer> stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamanio\t" + stack.size()); // O(1)
        System.out.println("Tope\t" + stack.peek()); // muestra el ultimo agregado sin sacarlo
        System.out.println("Tamanio\t" + stack.size()); // muestras el tamaño del arreglo
        System.out.println("Tope\t" + stack.pop());// muestra el el ultimo agregado pero sacandolo
        System.out.println("Tamanio\t" + stack.size());// muestra el tamaño - 1, por sacarlo anteriormente
        System.out.println("Pila\t" + stack);
    }

    private void runEjemplo1() {
        System.out.println("e1 - ESTA CON ARREGLO");

        int[] stack = new int[5];
        int size = 0;

        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        // Peek
        System.out.println("Top: " +  stack[size-1]);

        // Pop
        int value = stack[--size];
        
        System.out.println("Saque -> " + value);
        System.out.println("New top -> " + stack[size-1]);
        System.out.println("Tamanio -> " + size);
        System.out.println("Tamanio -> " + stack.length);

    }
}
