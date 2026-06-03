// Miles Hamilton-Sommer June 3rd 2026
// The most challenging part of managing links was to ensure
// that every relevant node's previous and next fields were updated appropriately
// to avoid a null error propagating during iteration.
// I ensured the list stayed circular by always linking tail to head and head to tail.
// I ensured the list was doubly linked by keeping 2 links for each element.
// The advantage is that you can iterate endlessly. The disadvantage is that you
// have to keep a running total of size instead of simply using while next != null
// to move around through the list.
// This isn't linked list related, but I wonder if it's possible to have a binary search tree
// that also points the left subtree at its right subtree.
// I'm pretty confident on linked lists though. My one question would be
// whether it's possible to have nodes of linked lists that are also
// vertically nodes on other linked lists.
// So like, node.up or node.down.
// I guess that's pretty much a graph.


public class Main {
    public static void main(String[] args) {
        Integer[] intTest = {2, 6, 1, 5, 3};
        CDLinkedList<Integer> ListOfIntegers = new CDLinkedList<>(intTest);
        System.out.println(ListOfIntegers);
        ListOfIntegers.insertAt(0, 7);
        System.out.println(ListOfIntegers);
        ListOfIntegers.insertAt(3, 7);
        System.out.println(ListOfIntegers);
        ListOfIntegers.insertAt(7, 7);
        System.out.println(ListOfIntegers);
        ListOfIntegers.addFirst(7);
        ListOfIntegers.addLast(7);
        System.out.println(ListOfIntegers);
        ListOfIntegers.removeLast();
        Node<Integer> TestNode = ListOfIntegers.getNode(0);
        int doubleSum = 0;
        for (int i = 0; i < ListOfIntegers.size()*2; i++) {
            doubleSum += TestNode.data;
            TestNode = TestNode.next;
        }
        System.out.println(doubleSum);
        ListOfIntegers.clear();
        System.out.println(ListOfIntegers);
        ListOfIntegers.addFirst(("Greggery").hashCode());
        System.out.println(ListOfIntegers);
        ListOfIntegers.addLast(("Peccary").hashCode());
        System.out.println(ListOfIntegers);
    }
}