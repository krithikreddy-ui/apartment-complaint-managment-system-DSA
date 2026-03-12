import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class CustomQueue<T> {
    private Node<T> head, tail;
    private int size;

    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    public void enqueue(T data) {
        Node<T> newNode = new Node<>(data);
        if (tail != null)
            tail.next = newNode;
        tail = newNode;
        if (head == null)
            head = newNode;
        size++;
    }

    public T dequeue() {
        if (isEmpty())
            throw new NoSuchElementException();
        T data = head.data;
        head = head.next;
        if (head == null)
            tail = null;
        size--;
        return data;
    }

    public boolean isEmpty() { return head == null; }
    public int size() { return size; }

    public List<T> toList() {
        List<T> list = new ArrayList<>();
        Node<T> current = head;
        while (current != null) {
            list.add(current.data);
            current = current.next;
        }
        return list;
    }
}
