package homework;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileAnalyzer {

    // Կարդալ ֆայլը և վերադարձնել դրա
    // ամբողջ պարունակությունը որպես String։
    public String readFile(String path) throws IOException {
        byte[] bytes = Files.readAllBytes(Paths.get(path));
        return new String(bytes, StandardCharsets.UTF_8);
    }

    private List<String> getWords(String path) throws IOException {
        List<String> words = new ArrayList<>();
        String content = readFile(path);

        for (String token : content.split("\\s+")) {
            int start = 0;
            int end = token.length();

            while (start < end && !Character.isLetterOrDigit(token.charAt(start))) {
                start++;
            }
            while (end > start && !Character.isLetterOrDigit(token.charAt(end - 1))) {
                end--;
            }
            if (start < end) {
                words.add(token.substring(start, end));
            }
        }
        return words;
    }

    // Հաշվել ֆայլում բոլոր բառերի քանակը։
    public int countWords(String path) throws IOException {
        return getWords(path).size();
    }

    // Հաշվել ֆայլում բոլոր սիմվոլների քանակը՝
    // ներառյալ բացատները և տողադարձերը։
    public int countCharacters(String path) throws IOException {
        return readFile(path).length();
    }

    // Հաշվել ֆայլում տողերի քանակը։
    public int countLines(String path) throws IOException {
        int count = 0;
        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get(path), StandardCharsets.UTF_8)) {
            while (reader.readLine() != null) {
                count++;
            }
        }
        return count;
    }

    // Հաշվել տրված բառի հանդիպումների քանակը։
    // Մեծատառերն ու փոքրատառերը տարբերություն չպետք է ունենան։
    public int countWordOccurrences(String path, String word)
            throws IOException {
        if (word == null || word.isEmpty()) {
            return 0;
        }
        int count = 0;
        for (String w : getWords(path)) {
            if (w.equalsIgnoreCase(word)) {
                count++;
            }
        }
        return count;
    }

    // Գտնել և վերադարձնել ֆայլի ամենաերկար բառը։
    // Եթե ֆայլը դատարկ է, վերադարձնել դատարկ String։
    public String findLongestWord(String path) throws IOException {
        String longest = "";
        for (String w : getWords(path)) {
            if (w.length() > longest.length()) {
                longest = w;
            }
        }
        return longest;
    }

    // Հաշվել ֆայլում տրված սիմվոլի հանդիպումների քանակը։
    public int countCharacter(String path, char c) throws IOException {
        int count = 0;
        for (char ch : readFile(path).toCharArray()) {
            if (ch == c) {
                count++;
            }
        }
        return count;
    }

    // Գտնել ֆայլում ամենաերկար տողը և վերադարձնել այն։
    public String findLongestLine(String path) throws IOException {
        String longest = "";
        try (BufferedReader reader = Files.newBufferedReader(
                Paths.get(path), StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.length() > longest.length()) {
                    longest = line;
                }
            }
        }
        return longest;
    }
}