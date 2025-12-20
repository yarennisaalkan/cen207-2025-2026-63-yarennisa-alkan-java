package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * KMP (Knuth-Morris-Pratt) String Arama Algoritmasi.
 * Proje ve gorev isimlerinde hizli arama icin kullanilir.
 * Zaman Karmasikligi: O(n + m) - n: metin uzunlugu, m: desen uzunlugu
 */
public class KmpAlgorithm implements Serializable {
    private static final long serialVersionUID = 1L;
    
    /**
     * LPS (Longest Proper Prefix which is also Suffix) dizisini hesaplar.
     * Bu dizi, eslesme basarisiz oldugunda nereye donulecegini belirler.
     * 
     * @param pattern Aranacak desen
     * @return LPS dizisi
     */
    public int[] computeLPSArray(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];
        
        if (m == 0) {
            return lps;
        }
        
        lps[0] = 0; // Ilk karakter icin LPS her zaman 0
        int len = 0; // Onceki en uzun prefix-suffix uzunlugu
        int i = 1;
        
        while (i < m) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        
        return lps;
    }
    
    /**
     * KMP algoritmasi ile metin icinde desen arar.
     * 
     * @param text Aranacak metin
     * @param pattern Aranacak desen
     * @return Bulunan tum indekslerin listesi
     */
    public List<Integer> search(String text, String pattern) {
        List<Integer> result = new ArrayList<>();
        
        if (text == null || pattern == null || pattern.isEmpty()) {
            return result;
        }
        
        int n = text.length();
        int m = pattern.length();
        
        if (m > n) {
            return result;
        }
        
        int[] lps = computeLPSArray(pattern);
        
        int i = 0; // text indeksi
        int j = 0; // pattern indeksi
        
        while (i < n) {
            if (pattern.charAt(j) == text.charAt(i)) {
                i++;
                j++;
            }
            
            if (j == m) {
                // Eslesme bulundu
                result.add(i - j);
                j = lps[j - 1];
            } else if (i < n && pattern.charAt(j) != text.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        
        return result;
    }
    
    /**
     * Desenin metinde bulunup bulunmadigini kontrol eder.
     * 
     * @param text Aranacak metin
     * @param pattern Aranacak desen
     * @return true eger desen bulunursa
     */
    public boolean contains(String text, String pattern) {
        return !search(text, pattern).isEmpty();
    }
    
    /**
     * Desenin metinde ilk gecis indeksini bulur.
     * 
     * @param text Aranacak metin
     * @param pattern Aranacak desen
     * @return Ilk gecis indeksi (-1 eger bulunamazsa)
     */
    public int indexOf(String text, String pattern) {
        List<Integer> indices = search(text, pattern);
        return indices.isEmpty() ? -1 : indices.get(0);
    }
    
    /**
     * Desenin metinde son gecis indeksini bulur.
     * 
     * @param text Aranacak metin
     * @param pattern Aranacak desen
     * @return Son gecis indeksi (-1 eger bulunamazsa)
     */
    public int lastIndexOf(String text, String pattern) {
        List<Integer> indices = search(text, pattern);
        return indices.isEmpty() ? -1 : indices.get(indices.size() - 1);
    }
    
    /**
     * Desenin metinde kac kere gectigini sayar.
     * 
     * @param text Aranacak metin
     * @param pattern Aranacak desen
     * @return Gecis sayisi
     */
    public int count(String text, String pattern) {
        return search(text, pattern).size();
    }
    
    /**
     * Buyuk/kucuk harf duyarsiz arama yapar.
     * 
     * @param text Aranacak metin
     * @param pattern Aranacak desen
     * @return Bulunan tum indekslerin listesi
     */
    public List<Integer> searchIgnoreCase(String text, String pattern) {
        if (text == null || pattern == null) {
            return new ArrayList<>();
        }
        return search(text.toLowerCase(), pattern.toLowerCase());
    }
    
    /**
     * Metinde deseni baska bir metinle degistirir.
     * 
     * @param text Kaynak metin
     * @param pattern Aranacak desen
     * @param replacement Degistirilecek metin
     * @return Degistirilmis metin
     */
    public String replace(String text, String pattern, String replacement) {
        if (text == null || pattern == null || pattern.isEmpty()) {
            return text;
        }
        
        List<Integer> indices = search(text, pattern);
        
        if (indices.isEmpty()) {
            return text;
        }
        
        StringBuilder result = new StringBuilder();
        int lastEnd = 0;
        
        for (int index : indices) {
            result.append(text.substring(lastEnd, index));
            result.append(replacement);
            lastEnd = index + pattern.length();
        }
        
        result.append(text.substring(lastEnd));
        
        return result.toString();
    }
    
    /**
     * Metinde desenin sadece ilk gecisini degistirir.
     * 
     * @param text Kaynak metin
     * @param pattern Aranacak desen
     * @param replacement Degistirilecek metin
     * @return Degistirilmis metin
     */
    public String replaceFirst(String text, String pattern, String replacement) {
        if (text == null || pattern == null || pattern.isEmpty()) {
            return text;
        }
        
        int index = indexOf(text, pattern);
        
        if (index == -1) {
            return text;
        }
        
        return text.substring(0, index) + replacement + text.substring(index + pattern.length());
    }
    
    /**
     * Metni desene gore boler.
     * 
     * @param text Bolunecek metin
     * @param delimiter Ayirici desen
     * @return Bolunmus parcalar
     */
    public String[] split(String text, String delimiter) {
        if (text == null || delimiter == null || delimiter.isEmpty()) {
            return new String[] { text };
        }
        
        List<Integer> indices = search(text, delimiter);
        
        if (indices.isEmpty()) {
            return new String[] { text };
        }
        
        List<String> parts = new ArrayList<>();
        int lastEnd = 0;
        
        for (int index : indices) {
            parts.add(text.substring(lastEnd, index));
            lastEnd = index + delimiter.length();
        }
        
        parts.add(text.substring(lastEnd));
        
        return parts.toArray(new String[0]);
    }
    
    /**
     * Birden fazla deseni tek seferde arar.
     * 
     * @param text Aranacak metin
     * @param patterns Aranacak desenler
     * @return Her desen icin bulunan indeksler
     */
    public List<List<Integer>> multiSearch(String text, String[] patterns) {
        List<List<Integer>> results = new ArrayList<>();
        
        for (String pattern : patterns) {
            results.add(search(text, pattern));
        }
        
        return results;
    }
    
    /**
     * Proje listesinde arama yapar.
     * 
     * @param projects Proje listesi
     * @param searchTerm Aranacak terim
     * @return Eslesen projeler
     */
    public List<Project> searchProjects(DoublyLinkedList<Project> projects, String searchTerm) {
        List<Project> results = new ArrayList<>();
        
        if (searchTerm == null || searchTerm.isEmpty()) {
            return results;
        }
        
        for (Project project : projects) {
            // Proje adinda veya aciklamasinda ara
            if (containsIgnoreCase(project.getProjectName(), searchTerm) ||
                containsIgnoreCase(project.getDescription(), searchTerm)) {
                results.add(project);
            }
        }
        
        return results;
    }
    
    /**
     * Gorev listesinde arama yapar.
     * 
     * @param tasks Gorev listesi
     * @param searchTerm Aranacak terim
     * @return Eslesen gorevler
     */
    public List<Task> searchTasks(DoublyLinkedList<Task> tasks, String searchTerm) {
        List<Task> results = new ArrayList<>();
        
        if (searchTerm == null || searchTerm.isEmpty()) {
            return results;
        }
        
        for (Task task : tasks) {
            if (containsIgnoreCase(task.getName(), searchTerm)) {
                results.add(task);
            }
        }
        
        return results;
    }
    
    /**
     * Buyuk/kucuk harf duyarsiz contains kontrolu.
     */
    private boolean containsIgnoreCase(String text, String pattern) {
        if (text == null || pattern == null) {
            return false;
        }
        return contains(text.toLowerCase(), pattern.toLowerCase());
    }
    
    /**
     * Iki string arasindaki en uzun ortak alt diziyi bulur.
     * 
     * @param s1 Birinci string
     * @param s2 Ikinci string
     * @return En uzun ortak alt dizi
     */
    public String longestCommonSubstring(String s1, String s2) {
        if (s1 == null || s2 == null || s1.isEmpty() || s2.isEmpty()) {
            return "";
        }
        
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];
        
        int maxLength = 0;
        int endIndex = 0;
        
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    if (dp[i][j] > maxLength) {
                        maxLength = dp[i][j];
                        endIndex = i;
                    }
                }
            }
        }
        
        return s1.substring(endIndex - maxLength, endIndex);
    }
    
    @Override
    public String toString() {
        return "KmpAlgorithm - Hizli String Arama";
    }
}
