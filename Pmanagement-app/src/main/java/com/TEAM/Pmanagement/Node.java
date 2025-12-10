package com.TEAM.Pmanagement;

import java.io.Serializable;

// Generic (<T>) yapi kullaniyoruz ki hem Task hem baska sey tutabilsin.
// Serializable yapiyoruz ki dosyaya kaydedilebilsin.
public class Node<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    T data;       // Dugumun tuttugu veri (Ornegin bir Task)
    Node<T> prev; // Onceki dugum
    Node<T> next; // Sonraki dugum

    public Node(T data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}