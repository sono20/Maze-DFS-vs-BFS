public class Stack {
    private Node top;
    private int size;

    private class Node{
        Position data;
        Node next;

        Node(Position data){
            this.data = data;
        }
    }

    public void push(Position data){
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
        size++;
    }

    public Position pop(){
        if (top == null){
            return null;
        }
        Position data = top.data;
        top = top.next;
        size--;
        return data;
    }

    public boolean isEmpty(){
        return top == null;
    }

    public int getSize(){
        return size;
    }
}
