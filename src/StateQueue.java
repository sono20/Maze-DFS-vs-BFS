public class StateQueue {
    private Node front, rear;

    private class Node{
        StateWithCollectibles data;
        Node next;

        public Node(StateWithCollectibles data){
            this.data = data;
        }
    }

    public void enqueue(StateWithCollectibles data){
        Node newNode = new Node(data);
        if (rear == null){
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public StateWithCollectibles dequeue() {
        if (front == null){
            return null;
        }
        StateWithCollectibles data = front.data;
        front = front.next;
        if (front == null){
            rear = null;
        }
        return data;
    }

    public boolean isEmpty() {
        return front == null;
    }
}
