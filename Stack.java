/**
 * Implements a generic stack.  
 * 
 * @author Kylie Reckner
 * @version December 6, 2026
 */
public class Stack<E> implements StackInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
        }
    }

    private Node<E> head;

    public Stack()
    {
        head = null;
    }

    //add the required methods here
    @Override
    public void push (E element){
        head = new Node<E>(element, head);
    }

    @Override
    public E pop(){
        if (isEmpty()){
            return null;
        }
        E value = head.value;
        head = head.next;
        return value;
    }

    @Override
    public E peek(){
        if (isEmpty()){
            return null;
        }
        return head.value;
    }

    @Override
    public boolean isEmpty(){
        return head == null;
    }

    @Override
    public void clear(){
        head = null;
    }
    
    public int search(Object obj){
        Node<E> current = head;
        int count = 1;
        int position = -1;
        while(current != null){
            if(current.value.equals(obj)){
                position = count;
                return position;
            }
            current = current.next;
            count++;
        }
        return position;
    }
    
    @Override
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
