import java.util.ArrayList;
import java.util.EmptyStackException;
import java.util.List;

public class CustomStack<T> {
    private Node<T> top;
    private int size;

    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    public void push(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = top;
        top = newNode;
        size++;
    }

    public T pop() {
        if (isEmpty())
            throw new EmptyStackException();
        T data = top.data;
        top = top.next;
        size--;
        return data;
    }

    public T peek() {
        if (isEmpty())
            throw new EmptyStackException();
        return top.data;
    }

    public boolean isEmpty() { return top == null; }
    public int size() { return size; }

    /**
     * Returns a list of the elements in stack order (top first) without modifying the stack.
     */
    public List<T> toList() {
        List<T> list = new ArrayList<>();
        CustomStack<T> temp = new CustomStack<>();
        while (!isEmpty()) {
            T item = pop();
            list.add(item);
            temp.push(item);
        }
        while (!temp.isEmpty()) {
            push(temp.pop());
        }
        return list;
    }
}
