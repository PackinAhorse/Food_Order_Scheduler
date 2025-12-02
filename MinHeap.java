/**
 * Jake Sheahan
 * 11/6/25
 *
 * Generic MinHeap implementation using an array.
 * Maintains the smallest element at the root and supports add/remove operations.
 */
public class MinHeap<T extends Comparable<T>> {
    private T[] heap;                // array storing heap elements
    private int size;                // number of active elements
    public static final int DEF_SIZE = 128; // default heap capacity

    public MinHeap() {
        init(DEF_SIZE);              // default constructor
    }

    public MinHeap(int capacity) {
        init(capacity);              // constructor with custom size
    }

    public void init(int capacity) {
        if (capacity <= 1) {
            heap = (T[])(new Comparable[DEF_SIZE]);
        } else {
            heap = (T[])(new Comparable[capacity]);
        }
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;            // true if heap has no elements
    }

    public int size() {
        return this.size;            // returns number of elements
    }

    public void add(T aData) {
        if (aData == null){
            return;
        }
        ensureCapacity();            
        heap[size] = aData;
        bubbleUp(size);              // bubble using the new element's index
        size++;
    }

    // bubbleUp from a given index (safer than relying on the field inside)
    private void bubbleUp(int currIndex) {
        while (currIndex > 0) {
            int parent = (currIndex - 1) / 2;
            if (heap[parent].compareTo(heap[currIndex]) > 0) {
                T temp = heap[parent];
                heap[parent] = heap[currIndex];
                heap[currIndex] = temp;
                currIndex = parent;
            } else {
                break;
            }
        }
    }

    public T remove() {
        if (size == 0) {
            return null;
        }
        T ret = heap[0];
        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;
        if (size > 0){ 
            bubbleDown(0);
        }
        return ret;
    }

    // bubbleDown starting from a given index
    private void bubbleDown(int currIndex) {
        while (currIndex * 2 + 1 < size) {
            int left = currIndex * 2 + 1;
            int right = currIndex * 2 + 2;
            int smallIndex = left;
            if (right < size && heap[left].compareTo(heap[right]) > 0) {
                smallIndex = right;
            }
            if (heap[currIndex].compareTo(heap[smallIndex]) > 0) {
                T temp = heap[currIndex];
                heap[currIndex] = heap[smallIndex];
                heap[smallIndex] = temp;
                currIndex = smallIndex;
            } else {
                break;
            }
        }
    }

    // Double capacity when full
    private void ensureCapacity() {
        if (size < heap.length){ 
            return;
        }
        T[] newHeap = (T[])(new Comparable[heap.length * 2]);
        System.arraycopy(heap, 0, newHeap, 0, heap.length);
        heap = newHeap;
    }

    // optional helper: peek at min (not required by assignment)
    public T peek() {
        if (size == 0) {
            return null;
        } else {
            return heap[0];
        }
    }
}
