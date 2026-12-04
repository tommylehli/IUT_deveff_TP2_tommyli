package linkedlist;

public class DLinkedList {

    private static class Node {
        private Integer element;
        private Node next;
        private Node prev;

        public Node(Integer s, Node p, Node n) {
            element = s;
            prev = p;
            next = n;
        }

        public Node(Integer s) {
            element = s;
            prev = null;
            next = null;
        }

        public Integer getElement() {
            return element;
        }

        public Node getNext() {
            return next;
        }

        public Node getPrev() {
            return prev;
        }

        public void setElement(Integer newElem) {
            element = newElem;
        }

        public void setNext(Node newNext) {
            next = newNext;
        }

        public void setPrev(Node newPrev) {
            prev = newPrev;
        }
    }

    private Node head;
    private Node tail;
    private long size;

    public DLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    public DLinkedList(Integer elem) {
        Node newNode = new Node(elem);
        head = newNode;
        tail = newNode;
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
        if(tail == null){
            return null;
        }
        return tail.getElement();
    }

    public void addFirst(Integer e) {
        Node newNode = new Node(e, null, head);
        if (this.isEmpty()) {
            head = newNode;
            tail = newNode;
        }
        else {
            head.setPrev(newNode);
            head = newNode;
        }
        size++;
    }

    public void addLast(Integer e) {
        Node newNode = new Node(e, tail, null);
        if (this.isEmpty()) {
            head = newNode;
            tail = newNode;
        }
        else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    public Integer removeFirst() {
        if (isEmpty()) {
            return null;
        }
        Node removed = head;
        head = head.getNext();
        if (head != null) {
            head.setPrev(null);
        } else {
            tail = null;
        }
        removed.setNext(null);
        removed.setPrev(null);
        size--;
        return removed.getElement();
    }

    public int countCircularNodes() {
        if (head == null) {
            return 0;
        }
        int count = 1;
        Node current = head.getNext();
        while (current != head && current != null) {
            count++;
            current = current.getNext();
        }
        return count;
    }
}