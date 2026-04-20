import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        MinHeap heap = new MinHeap();

        int opcion;

        do {
            System.out.println("\nMIN HEAP");
            System.out.println("1. Insertar");
            System.out.println("2. Eliminar mínimo");
            System.out.println("3. Ver mínimo (peek)");
            System.out.println("4. Heapify (crear desde lista)");
            System.out.println("5. Mostrar heap");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese valor: ");
                    int valor = sc.nextInt();
                    heap.insertar(valor);
                    break;

                case 2:
                    try {
                        System.out.println("Eliminado: " + heap.eliminarMin());
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        System.out.println("Mínimo: " + heap.peek());
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    ArrayList<Integer> lista = new ArrayList<>();
                    System.out.print("Cantidad de elementos: ");
                    int n = sc.nextInt();

                    for (int i = 0; i < n; i++) {
                        System.out.print("Valor: ");
                        lista.add(sc.nextInt());
                    }

                    heap.heapify(lista);
                    break;

                case 5:
                    heap.mostrar();
                    break;
            }

        } while (opcion != 0);

        sc.close();
    }
}
