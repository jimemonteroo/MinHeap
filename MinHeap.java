import java.util.ArrayList;

public class MinHeap {

    private ArrayList<Integer> heap;

    public MinHeap() {
        heap = new ArrayList<>();
    }

    public void insertar(int valor) {
        heap.add(valor);
        upHeapify(heap.size() - 1);
    }

    private void upHeapify(int i) {
        while (i > 0) {
            int padre = (i - 1) / 2;

            if (heap.get(i) < heap.get(padre)) {
                intercambiar(i, padre);
                i = padre;
            } else {
                break;
            }
        }
    }

    public int eliminarMin() {
        if (heap.isEmpty()) {
            throw new RuntimeException("Heap vacío");
        }

        int min = heap.get(0);
        int ultimo = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, ultimo);
            downHeapify(0);
        }

        return min;
    }

    private void downHeapify(int i) {
        int size = heap.size();

        while (true) {
            int izquierdo = 2 * i + 1;
            int derecho = 2 * i + 2;
            int menor = i;

            if (izquierdo < size && heap.get(izquierdo) < heap.get(menor)) {
                menor = izquierdo;
            }

            if (derecho < size && heap.get(derecho) < heap.get(menor)) {
                menor = derecho;
            }

            if (menor != i) {
                intercambiar(i, menor);
                i = menor;
            } else {
                break;
            }
        }
    }

    public int peek() {
        if (heap.isEmpty()) {
            throw new RuntimeException("Heap vacío");
        }
        return heap.get(0);
    }

    public void heapify(ArrayList<Integer> lista) {
        heap = lista;

        for (int i = heap.size() / 2 - 1; i >= 0; i--) {
            downHeapify(i);
        }
    }

    private void intercambiar(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void mostrar() {
        System.out.println(heap);
    }
}
