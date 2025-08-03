
package project_datastructure;

public class LinkedQueue<T> {

    private Node<T> front; // Reference to front queue node
    private Node<T> last; // Reference to last queue node
    private int size; // Number of elements in queue

   
    public LinkedQueue() {
        front = last = null;
        size = 0;
    }

    public int length() {
        return size;
    }

  
    public void clear() {
        front = last = null;
        size = 0;
    }

   
    public void enqueue(T data) {
        Node<T> temp = new Node<T>(data, null);
        if (size == 0) {
            front = last = temp;
        } else {
            last = last.next = temp;
        }
        size++;
    }

    
    public T dequeue() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return null;
        }
        T data = front.element; 
        front = front.next; 
        if (front == null) {
            last = front; 
        }
        size--;
        return data; 
    }

    
    public T frontValue() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return null;
        }
        return front.element;
    }
}
