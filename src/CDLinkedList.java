public class CDLinkedList<E> {
    private Node<E> head;
    private Node<E> tail;
    private int size = 0;

    public CDLinkedList() {

    }

    public CDLinkedList(E[] objects) {
        for (int i = 0; i < objects.length; i++) {
            addLast(objects[i]);
        }

    }

    public void addFirst(E data) {
        if (this.size == 0) {
            this.head = new Node<E>(head, head, data);
            this.tail = this.head;
            this.size++;
            return;
        }
        if (this.size == 1) {
            this.head = new Node<E>(tail, tail, data);
            this.tail.next = this.head;
            this.tail.prev = this.head;
            this.size++;
            return;
        }
        Node<E> newNode = new Node<E>(tail, head, data);
        this.head.prev = newNode;
        this.head = newNode;
        this.tail.next = newNode;
        this.size++;
    }

    public void addLast(E data) {
        if (this.size == 0) {
            this.head = new Node<E>(head, head, data);
            this.tail = this.head;
            this.size++;
            return;
        }
        if (this.size == 1) {
            this.tail = new Node<E>(head, head, data);
            this.head.prev = this.tail;
            this.head.next = this.tail;
            this.size++;
            return;
        }
        Node<E> newNode = new Node<E>(tail, head, data);
        this.tail.next = newNode;
        this.tail = newNode;
        this.head.prev = newNode;
        this.size++;
    }

    public E removeFirst() {
        if (this.size == 1) clear();
        E O = this.head.data;
        this.head = this.head.next;
        this.head.prev = this.tail;
        this.size--;
        return O;
    }

    public E removeLast() {
        if (this.size == 1) clear();
        E O = this.tail.data;
        this.tail = this.tail.prev;
        this.tail.next = this.head;
        this.size--;
        return O;
    }

    public void insertAt(int index, E data) {
        if (index > size) throw new RuntimeException("Index greater than size");
        if (this.size == 0) addFirst(data);
        if (this.size == 1) {
            if (index == 1) addLast(data);
            else addFirst(data);
        }

        Node<E> newNode = new Node<E>(data);
        Node<E> testNode = this.head;
        if (index == 0) addFirst(data);
        for (int i = 0; i < this.size; i++) {
            if (i == index-1) {
                Node<E> tempNode = testNode.next;
                testNode.next = newNode;
                tempNode.prev = newNode;
                newNode.next = tempNode;
                newNode.prev = testNode;
                size++;
                break;
            }
            testNode = testNode.next;
        }
    }

    public E get(int index) {
        Node<E> testNode = this.head;
        for (int i = 0; i < this.size; i++) {
            if (i == index) {
                break;
            }
            testNode = testNode.next;
        }
        return testNode.data;
    }

    public Node<E> getNode(int index) {
        Node<E> testNode = this.head;
        for (int i = 0; i < this.size; i++) {
            if (i == index) {
                break;
            }
            testNode = testNode.next;
        }
        return testNode;
    }

    public int size() {
        return this.size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    public String toString() {
        StringBuilder string = new StringBuilder();
        for (int i = 0; i < this.size; i++) {
            string.append(get(i) + " ");
        }
        return string.toString();
    }
}
