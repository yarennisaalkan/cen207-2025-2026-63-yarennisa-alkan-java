/**
 * @file KmpAlgorithm.java
 * @brief Knuth-Morris-Pratt string searching algorithm source file.
 */
package com.TEAM.Pmanagement;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * KMP (Knuth-Morris-Pratt) String Search Algorithm.
 * Used for fast searching in project and task names.
 * Time Complexity: O(n + m) - n: text length, m: pattern length
 */
public class KmpAlgorithm implements Serializable {
    /** Serial version UID. */
    private static final long serialVersionUID = 1L;

    /**
     * Default constructor for KmpAlgorithm.
     * Initializes KMP algorithm utility.
     */
    public KmpAlgorithm() {
        // Default constructor
    }

    /**
     * Calculates the LPS (Longest Proper Prefix which is also Suffix) array.
     * This array determines where to return when a match fails.
     * 
     * @param pattern Pattern to search for
     * @return LPS array
     */
    public int[] computeLPSArray(String pattern) {
        int m = pattern.length();
        int[] lps = new int[m];

        if (m == 0) {
            return lps;
        }

        lps[0] = 0; // LPS is always 0 for first character
        int len = 0; // Previous longest prefix-suffix length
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
     * Searches for pattern in text using KMP algorithm.
     * 
     * @param text    Text to search in
     * @param pattern Pattern to search for
     * @return List of all found indices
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

        int i = 0; // text index
        int j = 0; // pattern index

        while (i < n) {
            if (pattern.charAt(j) == text.charAt(i)) {
                // Characters match, advance both pointers
                i++;
                j++;
            }

            if (j == m) {
                // Full pattern match found at index (i - j)
                result.add(i - j);
                // Use LPS array to skip unnecessary comparisons
                j = lps[j - 1];
            } else if (i < n && pattern.charAt(j) != text.charAt(i)) {
                // Mismatch after j matches
                if (j != 0) {
                    // Use LPS array to backtrack pattern pointer efficiently
                    j = lps[j - 1];
                } else {
                    // No match possible starting here, advance text pointer
                    i++;
                }
            }
        }

        return result;
    }

    /**
     * Checks if pattern exists in text.
     * 
     * @param text    Text to search in
     * @param pattern Pattern to search for
     * @return true if pattern is found
     */
    public boolean contains(String text, String pattern) {
        return !search(text, pattern).isEmpty();
    }

    /**
     * Finds the first occurrence index of pattern in text.
     * 
     * @param text    Text to search in
     * @param pattern Pattern to search for
     * @return First occurrence index (-1 if not found)
     */
    public int indexOf(String text, String pattern) {
        List<Integer> indices = search(text, pattern);
        return indices.isEmpty() ? -1 : indices.get(0);
    }

    /**
     * Finds the last occurrence index of pattern in text.
     * 
     * @param text    Text to search in
     * @param pattern Pattern to search for
     * @return Last occurrence index (-1 if not found)
     */
    public int lastIndexOf(String text, String pattern) {
        List<Integer> indices = search(text, pattern);
        return indices.isEmpty() ? -1 : indices.get(indices.size() - 1);
    }

    /**
     * Counts how many times pattern appears in text.
     * 
     * @param text    Text to search in
     * @param pattern Pattern to search for
     * @return Occurrence count
     */
    public int count(String text, String pattern) {
        return search(text, pattern).size();
    }

    /**
     * Performs case-insensitive search.
     * 
     * @param text    Text to search in
     * @param pattern Pattern to search for
     * @return List of all found indices
     */
    public List<Integer> searchIgnoreCase(String text, String pattern) {
        if (text == null || pattern == null) {
            return new ArrayList<>();
        }
        return search(text.toLowerCase(), pattern.toLowerCase());
    }

    /**
     * Replaces pattern in text with another text.
     * 
     * @param text        Source text
     * @param pattern     Pattern to search for
     * @param replacement Replacement text
     * @return Modified text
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
     * Replaces only the first occurrence of pattern in text.
     * 
     * @param text        Source text
     * @param pattern     Pattern to search for
     * @param replacement Replacement text
     * @return Modified text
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
     * Splits text by pattern.
     * 
     * @param text      Text to split
     * @param delimiter Delimiter pattern
     * @return Split parts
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
     * Searches for multiple patterns at once.
     * 
     * @param text     Text to search in
     * @param patterns Patterns to search for
     * @return Found indices for each pattern
     */
    public List<List<Integer>> multiSearch(String text, String[] patterns) {
        List<List<Integer>> results = new ArrayList<>();

        for (String pattern : patterns) {
            results.add(search(text, pattern));
        }

        return results;
    }

    /**
     * Searches in project list.
     * 
     * @param projects   Project list
     * @param searchTerm Search term
     * @return Matching projects
     */
    public List<Project> searchProjects(DoublyLinkedList<Project> projects, String searchTerm) {
        List<Project> results = new ArrayList<>();

        if (projects == null || searchTerm == null || searchTerm.isEmpty()) {
            return results;
        }

        for (Project project : projects) {
            // Search in project name or description
            if (containsIgnoreCase(project.getProjectName(), searchTerm) ||
                    containsIgnoreCase(project.getDescription(), searchTerm)) {
                results.add(project);
            }
        }

        return results;
    }

    /**
     * Searches in task list.
     * 
     * @param tasks      Task list
     * @param searchTerm Search term
     * @return Matching tasks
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
     * Case-insensitive contains check.
     */
    /**
     * Case-insensitive contains check helper.
     * 
     * @param text    Text to search in
     * @param pattern Pattern to search for
     * @return true if pattern is found (case-insensitive)
     */
    private boolean containsIgnoreCase(String text, String pattern) {
        if (text == null || pattern == null) {
            return false;
        }
        return contains(text.toLowerCase(), pattern.toLowerCase());
    }

    /**
     * Finds the longest common substring between two strings.
     * 
     * @param s1 First string
     * @param s2 Second string
     * @return Longest common substring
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

    /**
     * Returns string representation.
     * 
     * @return String representation.
     */
    @Override
    public String toString() {
        return "KmpAlgorithm - Fast String Search";
    }
}
