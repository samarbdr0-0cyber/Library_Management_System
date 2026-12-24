/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library_management;

/**
 *
 * @author bebawy
 */
    public class SinglyLinkedList<E> {

    private static class Node<E> {

        private E element;
        private Node<E> next;

        public Node(E e, Node<E> n) {
            element = e;
            next = n;
        }

        public E getElement() {
            return element;
        }

        public Node<E> getNext() {
            return next;
        }

        public void setNext(Node<E> n) {
            next = n;
        }
    }

    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    public SinglyLinkedList() {
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public E first() {
        if (isEmpty()) {
            return null;
        }
        return head.getElement();
    }

    public E last() {
        if (isEmpty()) {
            return null;
        }
        return tail.getElement();
    }
    
    public void addFirst(E e) {
        head = new Node<>(e, head);

        if (size == 0) {
            tail = head;
        }

        size++;
    }

    public void addLast(E e) {
        Node<E> newest = new Node<>(e, null);

        if (isEmpty()) {
            head = newest;
        } else {
            tail.setNext(newest);
        }

        tail = newest;
        size++;
    }

    public E removeFirst() {
        if (isEmpty()) {
            return null;
        }

        E answer = head.getElement();
        head = head.getNext();
        size--;

        if (size == 0) {
            tail = null;
        }

        return answer;
    }
    
    public E removeLast() {

    if (isEmpty()) {
        return null;
    }

    E answer = tail.getElement();

    if (size == 1) {
        head = null;
        tail = null;
    } else {
        Node<E> current = head;

        while (current.getNext() != tail) {
            current = current.getNext();
        }

        current.setNext(null);
        tail = current;
    }

    size--;

    return answer;
}
    
    public void display() {

    Node<E> current = head;

    while (current != null) {
        System.out.println(current.getElement());
        current = current.getNext();
    }
}
    
    public E get(int index) {

    if (index < 0 || index >= size) {
        return null;
    }

    Node<E> current = head;

    for (int i = 0; i < index; i++) {
        current = current.getNext();
    }

    return current.getElement();
}
    
    public boolean remove(E e) {

    if (isEmpty()) {
        return false;
    }

    if (head.getElement().equals(e)) {
        removeFirst();
        return true;
    }

    Node<E> current = head;

    while (current.getNext() != null) {

        if (current.getNext().getElement().equals(e)) {

            if (current.getNext() == tail) {
                tail = current;
            }

            current.setNext(current.getNext().getNext());
            size--;

            return true;
        }

        current = current.getNext();
    }

    return false;
}
    
}
