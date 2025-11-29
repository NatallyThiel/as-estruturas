package br.edu.jogo.structures;

public class CircularLinkedList<T> {
    private Node<T> head;
    private int size = 0;

    public void add(T data) {
        Node<T> novo = new Node<>(data);

        if (head == null) {
            head = novo;
            novo.next = head;
        } else {
            Node<T> temp = head;
            while (temp.next != head) temp = temp.next;
            temp.next = novo;
            novo.next = head;
        }
        size++;
    }

    public T get(int index) {
        Node<T> temp = head;
        for(int i=0;i<index;i++) temp=temp.next;
        return temp.data;
    }

    public int size() { return size; }
}
