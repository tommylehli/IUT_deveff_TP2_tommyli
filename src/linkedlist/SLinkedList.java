package linkedlist;

public class SLinkedList {

    private static class Node {
        private Integer element;
        private Node next;

        public Node(Integer s, Node n) {
            element = s;
            next = n;
        }

        public Node(Integer s) {
            element = s;
            next = null;
        }

        public Integer getElement() {
            return element;
        }

        public Node getNext() {
            return next;
        }

        public void setElement(Integer newElem) {
            element = newElem;
        }

        // CORRECTION : setNext doit accepter un Node et non un Integer
        public void setNext(Node newNext) {
            next = newNext;
        }
    }

    private Node head;
    private long size;

    public SLinkedList() {
        head = null;
        size = 0;
    }

    public SLinkedList(Integer elem) {
        head = new Node(elem);
        size = 1;
    }

    public long size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public Integer first() {
        if(head == null){
            return null;
        }
        return head.getElement();
    }

    public Integer last() {
        if(head == null){
            return null;
        }
        Node currentNode = head;
        while (currentNode.getNext() != null) {
            currentNode = currentNode.getNext();
        }
        return currentNode.getElement();
    }

    public void addLast(Integer e) {
        Node newNode = new Node(e);
        if (this.isEmpty()) {
            head = newNode;
        } else {
            Node lastNode = head;
            while (lastNode.getNext() != null) {
                lastNode = lastNode.getNext();
            }
            lastNode.setNext(newNode);
        }
        size++;
    }

    public Integer removeFirst() {
        if (isEmpty()) {
            return null;
        }
        Node removed = head;
        head = head.getNext();
        removed.setNext(null);
        size--;
        return removed.getElement();
    }

    public Integer secondLast() {
        if (head == null || head.getNext() == null) {
            return null; // Pas assez d'éléments
        }
        Node current = head;
        while (current.getNext().getNext() != null) {
            current = current.getNext();
        }
        return current.getElement();
    }

    public void reverse() {
        Node prev = null;
        Node current = head;
        Node nextNode = null;

        while (current != null) {
            nextNode = current.getNext();
            current.setNext(prev);
            prev = current;
            current = nextNode;
        }
        head = prev;
    }

    public void exchange(Node x, Node y) {
        if (x == y || head == null) {
            return;
        }

        Node predX = null, predY = null;
        Node current = head;
        Node pred = null;

        while (current != null) {
            if (current == x) {
                predX = pred;
            }
            if (current == y) {
                predY = pred;
            }
            pred = current;
            current = current.getNext();
        }

        if ((x != head && predX == null) || (y != head && predY == null)) {
            return;
        }

        if (predX == null) {
            head = y;
        } else {
            predX.setNext(y);
        }

        if (predY == null) {
            head = x;
        } else {
            predY.setNext(x);
        }

        Node temp = x.getNext();
        x.setNext(y.getNext());
        y.setNext(temp);
    }
}