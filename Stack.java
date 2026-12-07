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
    public void push (E element){
        head = new Node<E>(element, head);
    }
    
    public E pop(){
        if (isEmpty()){
            return null;
        }
        E value = head.value;
        head = head.next;
        return value;
    }
    
    
}
