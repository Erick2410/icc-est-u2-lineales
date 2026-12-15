package stacks.exercises;


public class StackEjercicio4 {
    static class FixedStack {
        private int[] data;
        private int size;

        public FixedStack(int capacity) {
            data = new int[capacity];
            size = 0;
        }

        
        public void push(int v) {
            if (size == data.length) {
                System.out.println("Pila llena, no se puede insertar " + v);
                return;
            }
            data[size] = v;
            size++;
        }

        public int pop() {
            if (isEmpty()) {
                System.out.println("Pila vacía");
                return 0;
            }
            size--;
            return data[size];
        }

        public int peek() {
            if (isEmpty()) {
                System.out.println("Pila vacía");
                return 0;
            }
            return data[size - 1];
        }

        public int size() {
            return size;
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public void mostrar() {
            System.out.print("[");
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    System.out.print(", ");
                }
                System.out.print(data[i]);
            }
            System.out.print("]");
        }
    }

    public void run() {
        System.out.println("\n--- Ejercicio 3.04: Pila de capacidad fija ---");
        FixedStack s = new FixedStack(2);
        s.push(4);
        s.push(5);
        s.push(6);
        System.out.print("Estado después de intentar push 6: ");
        s.mostrar();
        System.out.println();

        FixedStack s2 = new FixedStack(1);
        s2.push(8);
        System.out.println("pop: " + s2.pop());
        s2.push(9);
        System.out.print("Después push 9: ");
        s2.mostrar();
        System.out.println();

        FixedStack s3 = new FixedStack(1);
        System.out.println("Adicional pop vacío: " + s3.pop());
    }
}
