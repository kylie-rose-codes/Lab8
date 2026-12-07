/**
 * Implements a generic queue.
 * 
 * @author (names)
 * @version (date)
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    public Queue()
    {
        head = null;
        tail = null;
    }
    
    public void enqueue(E element){
        Node<E> node = new Node<E> (element, null);
        if(isEmpty()){
            head = node;
            tail = node;
        }
        else{
            tail.next = node;
            node.previous = tail;
            tail = node;
        }
    }
    
    public E getFront(){
        if(isEmpty()){
            return null;
        }
        return head.value;
    }
    
    public boolean isEmpty(){
        return head == null;
    }
    
    public void clear(){
        head = null;
        tail = null;
    }
    
    public E dequeue(){
        if(isEmpty()){
            return null;
        }
        E value = head.value;
        if(head == tail){
            head = null;
            tail = null;
        }
        else{
            head = head.next;
            head.previous = null;
        }
        return value;
    }
    
    public String toString(){
        String result = "";
        Node<E> current = head;
        while(current != null){
            result += current.value;
            if(current.next != null){
                result += " ";
            }
            current = current.next;
        }
        return result;
    }
}
