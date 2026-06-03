public class Node<E> {
    Node<E> prev;
    Node<E> next;
    E data;
    public Node(Node<E> prev, Node<E> next, E data) {
        this.prev = prev;
        this.next = next;
        this.data = data;
    }
    public Node(E data) {
        this.data = data;
    }
}
