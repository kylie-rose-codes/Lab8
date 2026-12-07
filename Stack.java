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
}
