import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Simple min-heap priority queue for items that implement Comparable.
 */
public class MyPriorityQueue<T extends Comparable<? super T>> {
    private List<T> heap;

    public MyPriorityQueue() {
        heap = new ArrayList<>();
    }

    public void enqueue(T item) {
        heap.add(item);
        siftUp(heap.size() - 1);
    }

    public T dequeue() {
        if (isEmpty())
            throw new NoSuchElementException();
        T root = heap.get(0);
        T last = heap.remove(heap.size() - 1);
        if (!isEmpty()) {
            heap.set(0, last);
            siftDown(0);
        }
        return root;
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap.get(index).compareTo(heap.get(parent)) >= 0) break;
            swap(index, parent);
            index = parent;
        }
    }

    private void siftDown(int index) {
        int size = heap.size();
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;
            if (left < size && heap.get(left).compareTo(heap.get(smallest)) < 0)
                smallest = left;
            if (right < size && heap.get(right).compareTo(heap.get(smallest)) < 0)
                smallest = right;
            if (smallest == index) break;
            swap(index, smallest);
            index = smallest;
        }
    }

    private void swap(int i, int j) {
        T tmp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, tmp);
    }
}
