
public class StateStack {
    private Node top;

    private class Node{
        StateWithCollectibles data;
        Node next;

        public Node(StateWithCollectibles data){
            this.data = data;
        }
    }

    public void push(StateWithCollectibles data){
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;
    }

    public StateWithCollectibles pop(){
        if (top == null){
            return null;
        }
        StateWithCollectibles data = top.data;
        top = top.next;
        return data;
    }

    public boolean isEmpty(){
        return top == null;
    }
}
