package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DoublyLinkedList<T> implements Serializable, Iterable<T> {
    private static final long serialVersionUID = 1L;

    private Node<T> head; // Listenin basi
    private Node<T> tail; // Listenin sonu
    private int size;     // Eleman sayisi

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Listeye eleman ekleme (Sona ekler)
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        size++;
    }

    // Listeden eleman silme
    public boolean remove(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                if (current.prev != null) current.prev.next = current.next;
                else head = current.next; // Bastan siliyorsak

                if (current.next != null) current.next.prev = current.prev;
                else tail = current.prev; // Sondan siliyorsak

                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    // Foreach dongusu ile gezebilmek icin Iterator
    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T data = current.data;
                current = current.next;
                return data;
            }
        };
    }
}