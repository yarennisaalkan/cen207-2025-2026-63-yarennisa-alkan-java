package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Cift yonlu bagli liste implementasyonu.
 * Her dugum onceki ve sonraki dugume referans tutar.
 * 
 * @param <T> Generic tip parametresi
 */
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

    /**
     * Listeye eleman ekleme (Sona ekler)
     * @param data Eklenecek veri
     */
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

    /**
     * Listenin basina eleman ekler
     * @param data Eklenecek veri
     */
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        size++;
    }

    /**
     * Belirli bir indekse eleman ekler
     * @param index Indeks
     * @param data Eklenecek veri
     */
    public void addAt(int index, T data) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Gecersiz indeks: " + index);
        }
        
        if (index == 0) {
            addFirst(data);
        } else if (index == size) {
            add(data);
        } else {
            Node<T> current = getNodeAt(index);
            Node<T> newNode = new Node<>(data);
            newNode.prev = current.prev;
            newNode.next = current;
            current.prev.next = newNode;
            current.prev = newNode;
            size++;
        }
    }

    /**
     * Listeden eleman silme
     * @param data Silinecek veri
     * @return true eger basarili ise
     */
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

    /**
     * Bastan eleman siler
     * @return Silinen eleman
     */
    public T removeFirst() {
        if (head == null) {
            throw new NoSuchElementException("Liste bos!");
        }
        T data = head.data;
        head = head.next;
        if (head != null) {
            head.prev = null;
        } else {
            tail = null;
        }
        size--;
        return data;
    }

    /**
     * Sondan eleman siler
     * @return Silinen eleman
     */
    public T removeLast() {
        if (tail == null) {
            throw new NoSuchElementException("Liste bos!");
        }
        T data = tail.data;
        tail = tail.prev;
        if (tail != null) {
            tail.next = null;
        } else {
            head = null;
        }
        size--;
        return data;
    }

    /**
     * Belirli indeksteki elemani siler
     * @param index Indeks
     * @return Silinen eleman
     */
    public T removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Gecersiz indeks: " + index);
        }
        
        if (index == 0) {
            return removeFirst();
        } else if (index == size - 1) {
            return removeLast();
        } else {
            Node<T> current = getNodeAt(index);
            current.prev.next = current.next;
            current.next.prev = current.prev;
            size--;
            return current.data;
        }
    }

    /**
     * Belirli indeksteki elemani dondurur
     * @param index Indeks
     * @return Eleman
     */
    public T get(int index) {
        return getNodeAt(index).data;
    }

    /**
     * Ilk elemani dondurur
     * @return Ilk eleman
     */
    public T getFirst() {
        if (head == null) {
            throw new NoSuchElementException("Liste bos!");
        }
        return head.data;
    }

    /**
     * Son elemani dondurur
     * @return Son eleman
     */
    public T getLast() {
        if (tail == null) {
            throw new NoSuchElementException("Liste bos!");
        }
        return tail.data;
    }

    /**
     * Belirli indeksteki elemani gunceller
     * @param index Indeks
     * @param data Yeni veri
     */
    public void set(int index, T data) {
        getNodeAt(index).data = data;
    }

    /**
     * Elemanin listede olup olmadigini kontrol eder
     * @param data Aranan veri
     * @return true eger varsa
     */
    public boolean contains(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Elemanin indeksini dondurur
     * @param data Aranan veri
     * @return Indeks (-1 eger bulunamazsa)
     */
    public int indexOf(T data) {
        Node<T> current = head;
        int index = 0;
        while (current != null) {
            if (current.data.equals(data)) {
                return index;
            }
            current = current.next;
            index++;
        }
        return -1;
    }

    /**
     * Listeyi temizler
     */
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Listeyi tersine cevirir
     */
    public void reverse() {
        Node<T> current = head;
        Node<T> temp = null;
        
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }
        
        // Head ve tail degistir
        temp = head;
        head = tail;
        tail = temp;
    }

    /**
     * Listeyi diziye donusturur
     * @return Dizi
     */
    @SuppressWarnings("unchecked")
    public Object[] toArray() {
        Object[] array = new Object[size];
        Node<T> current = head;
        int index = 0;
        while (current != null) {
            array[index++] = current.data;
            current = current.next;
        }
        return array;
    }

    // Yardimci metot: Belirli indeksteki dugumu alir
    private Node<T> getNodeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Gecersiz indeks: " + index);
        }
        
        Node<T> current;
        if (index < size / 2) {
            // Bastan iterable
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            // Sondan iterable (daha hizli)
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }
        return current;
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

    /**
     * Tersden iterator dondurur
     * @return Ters iterator
     */
    public Iterator<T> reverseIterator() {
        return new Iterator<T>() {
            private Node<T> current = tail;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T data = current.data;
                current = current.prev;
                return data;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(" <-> ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }

    // ==================== XOR LINKED LIST (SIMULATED) ====================
    
    /**
     * XOR Linked List simulasyonu.
     * Java'da gercek XOR pointer arithmetigi yapilamadigi icin,
     * burada indeks tabanli bir simulasyon kullaniyoruz.
     * Bellek verimli cift yonlu gecis icin tasarlanmistir.
     * 
     * @param <E> Generic tip
     */
    public static class XORLinkedList<E> implements Serializable, Iterable<E> {
        private static final long serialVersionUID = 1L;
        
        private java.util.ArrayList<XORNode<E>> nodes;
        private int headIndex;
        private int tailIndex;
        private int size;
        
        private static class XORNode<E> implements Serializable {
            private static final long serialVersionUID = 1L;
            E data;
            int xorPtr; // prev XOR next (simulasyon icin prev + next)
            int prev;
            int next;
            
            XORNode(E data) {
                this.data = data;
                this.xorPtr = 0;
                this.prev = -1;
                this.next = -1;
            }
        }
        
        public XORLinkedList() {
            this.nodes = new java.util.ArrayList<>();
            this.headIndex = -1;
            this.tailIndex = -1;
            this.size = 0;
        }
        
        /**
         * Sona eleman ekler
         * @param data Eklenecek veri
         */
        public void add(E data) {
            XORNode<E> newNode = new XORNode<>(data);
            int newIndex = nodes.size();
            nodes.add(newNode);
            
            if (headIndex == -1) {
                headIndex = tailIndex = newIndex;
            } else {
                XORNode<E> tailNode = nodes.get(tailIndex);
                tailNode.next = newIndex;
                tailNode.xorPtr = tailNode.prev ^ newIndex;
                
                newNode.prev = tailIndex;
                newNode.xorPtr = tailIndex ^ (-1);
                tailIndex = newIndex;
            }
            size++;
        }
        
        /**
         * Basa eleman ekler
         * @param data Eklenecek veri
         */
        public void addFirst(E data) {
            XORNode<E> newNode = new XORNode<>(data);
            int newIndex = nodes.size();
            nodes.add(newNode);
            
            if (headIndex == -1) {
                headIndex = tailIndex = newIndex;
            } else {
                XORNode<E> headNode = nodes.get(headIndex);
                headNode.prev = newIndex;
                headNode.xorPtr = newIndex ^ headNode.next;
                
                newNode.next = headIndex;
                newNode.xorPtr = (-1) ^ headIndex;
                headIndex = newIndex;
            }
            size++;
        }
        
        /**
         * Elemani dondurur
         * @param index Indeks
         * @return Eleman
         */
        public E get(int index) {
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Gecersiz indeks: " + index);
            }
            
            int currentIndex = headIndex;
            for (int i = 0; i < index; i++) {
                currentIndex = nodes.get(currentIndex).next;
            }
            
            return nodes.get(currentIndex).data;
        }
        
        /**
         * Bastan eleman siler
         * @return Silinen eleman
         */
        public E removeFirst() {
            if (size == 0) {
                throw new NoSuchElementException("Liste bos!");
            }
            
            XORNode<E> headNode = nodes.get(headIndex);
            E data = headNode.data;
            
            if (size == 1) {
                headIndex = tailIndex = -1;
            } else {
                int nextIndex = headNode.next;
                XORNode<E> nextNode = nodes.get(nextIndex);
                nextNode.prev = -1;
                nextNode.xorPtr = (-1) ^ nextNode.next;
                headIndex = nextIndex;
            }
            
            size--;
            return data;
        }
        
        /**
         * Sondan eleman siler
         * @return Silinen eleman
         */
        public E removeLast() {
            if (size == 0) {
                throw new NoSuchElementException("Liste bos!");
            }
            
            XORNode<E> tailNode = nodes.get(tailIndex);
            E data = tailNode.data;
            
            if (size == 1) {
                headIndex = tailIndex = -1;
            } else {
                int prevIndex = tailNode.prev;
                XORNode<E> prevNode = nodes.get(prevIndex);
                prevNode.next = -1;
                prevNode.xorPtr = prevNode.prev ^ (-1);
                tailIndex = prevIndex;
            }
            
            size--;
            return data;
        }
        
        /**
         * Eleman sayisi
         * @return Boyut
         */
        public int size() {
            return size;
        }
        
        /**
         * Liste bos mu
         * @return true eger bos ise
         */
        public boolean isEmpty() {
            return size == 0;
        }
        
        /**
         * Ileri iterator
         */
        @Override
        public Iterator<E> iterator() {
            return new Iterator<E>() {
                int currentIndex = headIndex;
                
                @Override
                public boolean hasNext() {
                    return currentIndex != -1;
                }
                
                @Override
                public E next() {
                    if (!hasNext()) throw new NoSuchElementException();
                    XORNode<E> node = nodes.get(currentIndex);
                    E data = node.data;
                    currentIndex = node.next;
                    return data;
                }
            };
        }
        
        /**
         * Geri iterator (cift yonlu gecis)
         * @return Ters iterator
         */
        public Iterator<E> reverseIterator() {
            return new Iterator<E>() {
                int currentIndex = tailIndex;
                
                @Override
                public boolean hasNext() {
                    return currentIndex != -1;
                }
                
                @Override
                public E next() {
                    if (!hasNext()) throw new NoSuchElementException();
                    XORNode<E> node = nodes.get(currentIndex);
                    E data = node.data;
                    currentIndex = node.prev;
                    return data;
                }
            };
        }
        
        /**
         * Bellek kullanimini gosterir
         * @return Bellek kullanimi bilgisi
         */
        public String getMemoryInfo() {
            // XOR linked list'te her dugum sadece bir pointer tutar (teorik)
            // Simule edilmis versiyonda extra prev/next var
            return String.format("XORLinkedList{size=%d, nodes=%d, theoreticalPointers=%d}",
                    size, nodes.size(), size);
        }
        
        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("XOR[");
            int currentIndex = headIndex;
            while (currentIndex != -1) {
                XORNode<E> node = nodes.get(currentIndex);
                sb.append(node.data);
                if (node.next != -1) {
                    sb.append(" <-> ");
                }
                currentIndex = node.next;
            }
            sb.append("]");
            return sb.toString();
        }
    }
}
