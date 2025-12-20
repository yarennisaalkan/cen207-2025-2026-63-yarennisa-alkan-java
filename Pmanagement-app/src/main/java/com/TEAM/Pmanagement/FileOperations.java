package com.TEAM.Pmanagement;

import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * Dosya islemleri sinifi - Binary dosya okuma/yazma, veri sikistirma ve
 * hizli arama teknikleri (Progressive Overflow, Linear Probing, Double Hashing).
 */
public class FileOperations implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String baseDirectory;
    
    /**
     * Varsayilan dizinle FileOperations olusturur
     */
    public FileOperations() {
        this(".");
    }
    
    /**
     * Belirtilen dizinle FileOperations olusturur
     * @param baseDirectory Temel dizin
     */
    public FileOperations(String baseDirectory) {
        this.baseDirectory = baseDirectory;
    }
    
    // ==================== BINARY FILE OPERATIONS ====================
    
    /**
     * Nesneyi binary dosyaya yazar
     * @param obj Yazilacak nesne
     * @param filename Dosya adi
     * @return true eger basarili ise
     */
    public boolean writeObject(Object obj, String filename) {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(getFullPath(filename)))) {
            oos.writeObject(obj);
            return true;
        } catch (IOException e) {
            System.err.println("Yazma hatasi: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Binary dosyadan nesne okur
     * @param filename Dosya adi
     * @return Okunan nesne (hata durumunda null)
     */
    public Object readObject(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream(getFullPath(filename)))) {
            return ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Okuma hatasi: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Proje listesini dosyaya yazar
     * @param projects Proje listesi
     * @param filename Dosya adi
     * @return true eger basarili ise
     */
    public boolean writeProjects(List<Project> projects, String filename) {
        return writeObject(projects, filename);
    }
    
    /**
     * Dosyadan proje listesi okur
     * @param filename Dosya adi
     * @return Proje listesi
     */
    @SuppressWarnings("unchecked")
    public List<Project> readProjects(String filename) {
        Object obj = readObject(filename);
        if (obj instanceof List) {
            return (List<Project>) obj;
        }
        return new ArrayList<>();
    }
    
    /**
     * Kullanici listesini dosyaya yazar
     * @param users Kullanici listesi
     * @param filename Dosya adi
     * @return true eger basarili ise
     */
    public boolean writeUsers(List<User> users, String filename) {
        return writeObject(users, filename);
    }
    
    /**
     * Dosyadan kullanici listesi okur
     * @param filename Dosya adi
     * @return Kullanici listesi
     */
    @SuppressWarnings("unchecked")
    public List<User> readUsers(String filename) {
        Object obj = readObject(filename);
        if (obj instanceof List) {
            return (List<User>) obj;
        }
        return new ArrayList<>();
    }
    
    // ==================== TEXT FILE OPERATIONS ====================
    
    /**
     * Metni dosyaya yazar
     * @param content Icerik
     * @param filename Dosya adi
     * @return true eger basarili ise
     */
    public boolean writeText(String content, String filename) {
        try {
            Files.write(Paths.get(getFullPath(filename)), content.getBytes());
            return true;
        } catch (IOException e) {
            System.err.println("Yazma hatasi: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Dosyadan metin okur
     * @param filename Dosya adi
     * @return Dosya icerigi
     */
    public String readText(String filename) {
        try {
            return new String(Files.readAllBytes(Paths.get(getFullPath(filename))));
        } catch (IOException e) {
            System.err.println("Okuma hatasi: " + e.getMessage());
            return "";
        }
    }
    
    /**
     * Satirlari dosyaya yazar
     * @param lines Satirlar
     * @param filename Dosya adi
     * @return true eger basarili ise
     */
    public boolean writeLines(List<String> lines, String filename) {
        try {
            Files.write(Paths.get(getFullPath(filename)), lines);
            return true;
        } catch (IOException e) {
            System.err.println("Yazma hatasi: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Dosyadan satirlari okur
     * @param filename Dosya adi
     * @return Satir listesi
     */
    public List<String> readLines(String filename) {
        try {
            return Files.readAllLines(Paths.get(getFullPath(filename)));
        } catch (IOException e) {
            System.err.println("Okuma hatasi: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    // ==================== CSV OPERATIONS ====================
    
    /**
     * Projeleri CSV formatinda disa aktarir
     * @param projects Proje listesi
     * @param filename Dosya adi
     * @return true eger basarili ise
     */
    public boolean exportProjectsToCSV(List<Project> projects, String filename) {
        List<String> lines = new ArrayList<>();
        lines.add("ID,Proje Adi,Aciklama,Gorev Sayisi");
        
        for (Project p : projects) {
            lines.add(String.format("%d,\"%s\",\"%s\",%d",
                    p.getId(),
                    p.getProjectName().replace("\"", "\"\""),
                    p.getDescription().replace("\"", "\"\""),
                    p.getTasks().size()));
        }
        
        return writeLines(lines, filename);
    }
    
    /**
     * Gorevleri CSV formatinda disa aktarir
     * @param tasks Gorev listesi
     * @param filename Dosya adi
     * @return true eger basarili ise
     */
    public boolean exportTasksToCSV(DoublyLinkedList<Task> tasks, String filename) {
        List<String> lines = new ArrayList<>();
        lines.add("ID,Gorev Adi,Durum,Atanan Kullanici");
        
        for (Task t : tasks) {
            String userName = t.getAssignedUser() != null ? t.getAssignedUser().getUsername() : "";
            lines.add(String.format("%d,\"%s\",\"%s\",\"%s\"",
                    t.getId(),
                    t.getName().replace("\"", "\"\""),
                    t.getStatus().replace("\"", "\"\""),
                    userName));
        }
        
        return writeLines(lines, filename);
    }
    
    // ==================== FILE UTILITY METHODS ====================
    
    /**
     * Dosyanin var olup olmadigini kontrol eder
     * @param filename Dosya adi
     * @return true eger dosya varsa
     */
    public boolean fileExists(String filename) {
        return Files.exists(Paths.get(getFullPath(filename)));
    }
    
    /**
     * Dosyayi siler
     * @param filename Dosya adi
     * @return true eger basarili ise
     */
    public boolean deleteFile(String filename) {
        try {
            return Files.deleteIfExists(Paths.get(getFullPath(filename)));
        } catch (IOException e) {
            System.err.println("Silme hatasi: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Dosya boyutunu dondurur
     * @param filename Dosya adi
     * @return Dosya boyutu (byte)
     */
    public long getFileSize(String filename) {
        try {
            return Files.size(Paths.get(getFullPath(filename)));
        } catch (IOException e) {
            return -1;
        }
    }
    
    /**
     * Dizin olusturur
     * @param dirName Dizin adi
     * @return true eger basarili ise
     */
    public boolean createDirectory(String dirName) {
        try {
            Files.createDirectories(Paths.get(getFullPath(dirName)));
            return true;
        } catch (IOException e) {
            System.err.println("Dizin olusturma hatasi: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Dizindeki dosyalari listeler
     * @param dirName Dizin adi
     * @return Dosya adlari listesi
     */
    public List<String> listFiles(String dirName) {
        List<String> files = new ArrayList<>();
        try {
            Files.list(Paths.get(getFullPath(dirName)))
                    .forEach(path -> files.add(path.getFileName().toString()));
        } catch (IOException e) {
            System.err.println("Listeleme hatasi: " + e.getMessage());
        }
        return files;
    }
    
    /**
     * Dosyayi kopyalar
     * @param source Kaynak dosya
     * @param destination Hedef dosya
     * @return true eger basarili ise
     */
    public boolean copyFile(String source, String destination) {
        try {
            Files.copy(Paths.get(getFullPath(source)),
                    Paths.get(getFullPath(destination)),
                    StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException e) {
            System.err.println("Kopyalama hatasi: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Dosyayi tasir
     * @param source Kaynak dosya
     * @param destination Hedef dosya
     * @return true eger basarili ise
     */
    public boolean moveFile(String source, String destination) {
        try {
            Files.move(Paths.get(getFullPath(source)),
                    Paths.get(getFullPath(destination)),
                    StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException e) {
            System.err.println("Tasima hatasi: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Tam dosya yolunu dondurur
     */
    private String getFullPath(String filename) {
        if (filename.startsWith("/") || filename.contains(":")) {
            return filename; // Zaten tam yol
        }
        return baseDirectory + File.separator + filename;
    }
    
    /**
     * Temel dizini dondurur
     * @return Temel dizin
     */
    public String getBaseDirectory() {
        return baseDirectory;
    }
    
    /**
     * Temel dizini ayarlar
     * @param baseDirectory Yeni temel dizin
     */
    public void setBaseDirectory(String baseDirectory) {
        this.baseDirectory = baseDirectory;
    }
    
    // ==================== FILE INDEX WITH PROGRESSIVE OVERFLOW ====================
    
    /**
     * Progressive Overflow ile dosya indeksleme sinifi.
     * Hizli arama ve cakisma cozumu icin kullanilir.
     */
    public static class FileIndex implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String[] primaryArea;
        private String[] overflowArea;
        private int primarySize;
        private int overflowSize;
        private int primaryUsed;
        private int overflowUsed;
        
        public FileIndex(int primarySize, int overflowSize) {
            this.primarySize = primarySize;
            this.overflowSize = overflowSize;
            this.primaryArea = new String[primarySize];
            this.overflowArea = new String[overflowSize];
            this.primaryUsed = 0;
            this.overflowUsed = 0;
        }
        
        private int hash(String key) {
            return Math.abs(key.hashCode()) % primarySize;
        }
        
        /**
         * Anahtari indekse ekler
         * @param key Anahtar
         * @return true eger basarili ise
         */
        public boolean insert(String key) {
            int index = hash(key);
            
            // Birincil alanda bos yer ara
            if (primaryArea[index] == null) {
                primaryArea[index] = key;
                primaryUsed++;
                return true;
            }
            
            // Overflow alanina ekle
            if (overflowUsed < overflowSize) {
                overflowArea[overflowUsed] = key;
                overflowUsed++;
                return true;
            }
            
            return false; // Her iki alan da dolu
        }
        
        /**
         * Anahtari arar
         * @param key Anahtar
         * @return Bulundugu indeks (-1 eger bulunamazsa)
         */
        public int search(String key) {
            int index = hash(key);
            
            // Birincil alanda ara
            if (primaryArea[index] != null && primaryArea[index].equals(key)) {
                return index;
            }
            
            // Overflow alaninda ara
            for (int i = 0; i < overflowUsed; i++) {
                if (overflowArea[i] != null && overflowArea[i].equals(key)) {
                    return primarySize + i;
                }
            }
            
            return -1;
        }
        
        /**
         * Anahtari siler
         * @param key Anahtar
         * @return true eger basarili ise
         */
        public boolean delete(String key) {
            int index = hash(key);
            
            if (primaryArea[index] != null && primaryArea[index].equals(key)) {
                primaryArea[index] = null;
                primaryUsed--;
                return true;
            }
            
            for (int i = 0; i < overflowUsed; i++) {
                if (overflowArea[i] != null && overflowArea[i].equals(key)) {
                    overflowArea[i] = null;
                    return true;
                }
            }
            
            return false;
        }
        
        /**
         * Birincil alan doluluk orani
         * @return Doluluk orani
         */
        public double getPrimaryLoadFactor() {
            return (double) primaryUsed / primarySize;
        }
        
        /**
         * Overflow kullanim orani
         * @return Kullanim orani
         */
        public double getOverflowUsage() {
            return (double) overflowUsed / overflowSize;
        }
        
        /**
         * Toplam kayit sayisi
         * @return Kayit sayisi
         */
        public int getTotalRecords() {
            return primaryUsed + overflowUsed;
        }
    }
    
    // ==================== LINEAR QUOTIENT HASHING ====================
    
    /**
     * Linear Quotient hashing ile dosya indeksleme.
     */
    public static class LinearQuotientIndex implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String[] table;
        private int size;
        private int used;
        
        public LinearQuotientIndex(int size) {
            // Size must be prime for better distribution
            this.size = nextPrime(size);
            this.table = new String[this.size];
            this.used = 0;
        }
        
        private int nextPrime(int n) {
            while (!isPrime(n)) n++;
            return n;
        }
        
        private boolean isPrime(int n) {
            if (n < 2) return false;
            if (n == 2) return true;
            if (n % 2 == 0) return false;
            for (int i = 3; i * i <= n; i += 2) {
                if (n % i == 0) return false;
            }
            return true;
        }
        
        private int hash(String key) {
            return Math.abs(key.hashCode()) % size;
        }
        
        private int quotient(String key) {
            int q = Math.abs(key.hashCode()) / size;
            return q == 0 ? 1 : q; // 0 olamaz
        }
        
        public boolean insert(String key) {
            if (used >= size * 0.8) return false; // %80 doluluk limiti
            
            int index = hash(key);
            int step = quotient(key);
            
            while (table[index] != null) {
                if (table[index].equals(key)) return true; // Zaten var
                index = (index + step) % size;
            }
            
            table[index] = key;
            used++;
            return true;
        }
        
        public int search(String key) {
            int index = hash(key);
            int step = quotient(key);
            int startIndex = index;
            
            while (table[index] != null) {
                if (table[index].equals(key)) return index;
                index = (index + step) % size;
                if (index == startIndex) break;
            }
            
            return -1;
        }
        
        public boolean delete(String key) {
            int index = search(key);
            if (index != -1) {
                table[index] = null;
                used--;
                return true;
            }
            return false;
        }
        
        public int getSize() { return size; }
        public int getUsed() { return used; }
        public double getLoadFactor() { return (double) used / size; }
    }
    
    // ==================== BRENT'S METHOD ====================
    
    /**
     * Brent's Method ile hashing - cakisma durumunda mevcut elemani tasir.
     */
    public static class BrentHashIndex implements Serializable {
        private static final long serialVersionUID = 1L;
        
        private String[] table;
        private int size;
        private int used;
        
        public BrentHashIndex(int size) {
            this.size = size;
            this.table = new String[size];
            this.used = 0;
        }
        
        private int hash(String key) {
            return Math.abs(key.hashCode()) % size;
        }
        
        private int hash2(String key) {
            return 1 + (Math.abs(key.hashCode()) % (size - 1));
        }
        
        public boolean insert(String key) {
            if (used >= size * 0.8) return false;
            
            int index = hash(key);
            int step = hash2(key);
            
            if (table[index] == null) {
                table[index] = key;
                used++;
                return true;
            }
            
            // Brent's optimization: mevcut elemani tasimak daha mi iyi?
            String existingKey = table[index];
            int existingStep = hash2(existingKey);
            int newPos = (index + step) % size;
            int existingNewPos = (index + existingStep) % size;
            
            // Yeni eleman icin daha iyi pozisyon varsa
            if (table[newPos] == null) {
                table[newPos] = key;
                used++;
                return true;
            }
            
            // Mevcut elemani tasimak daha iyiyse
            if (table[existingNewPos] == null) {
                table[existingNewPos] = existingKey;
                table[index] = key;
                used++;
                return true;
            }
            
            // Normal linear probing
            while (table[newPos] != null) {
                newPos = (newPos + step) % size;
                if (newPos == index) return false;
            }
            
            table[newPos] = key;
            used++;
            return true;
        }
        
        public int search(String key) {
            int index = hash(key);
            int step = hash2(key);
            int startIndex = index;
            
            while (table[index] != null) {
                if (table[index].equals(key)) return index;
                index = (index + step) % size;
                if (index == startIndex) break;
            }
            
            return -1;
        }
        
        public boolean delete(String key) {
            int index = search(key);
            if (index != -1) {
                table[index] = null;
                used--;
                return true;
            }
            return false;
        }
        
        public int getSize() { return size; }
        public int getUsed() { return used; }
    }
    
    @Override
    public String toString() {
        return "FileOperations{baseDirectory='" + baseDirectory + "'}";
    }
}
