import org.w3c.dom.Node;

public class Queue {
    private Node front, rear;
    private int size;

    private class Node {
        Position data;
        Node next;

        Node(Position data) {
            this.data = data;
        }
    }

    public void enqueue(Position data){
        Node newNode = new Node(data);
        if (rear == null){
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public Position dequeue(){
        if (front == null){
            return null;
        }
        Position data = front.data;
        front = front.next;
        if (front == null){
            rear = null;
        }
        size--;
        return data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int getSize(){
        return size;
    }
}
