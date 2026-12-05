package homework;

import java.io.IOException;
import java.nio.file.NoSuchFileException;

public class FileAnalyzerMain {
    public static void main(String[] args) {

        FileAnalyzer analyzer = new FileAnalyzer();

        String path = "sample.txt";


        runAllMethods(analyzer, path);

        System.out.println();
        System.out.println("Սխալի ստուգում");
        runAllMethods(analyzer, "not_existing_file.txt");
    }

    private static void runAllMethods(FileAnalyzer analyzer, String path) {
        try {

            String content = analyzer.readFile(path);
            int words = analyzer.countWords(path);
            int characters = analyzer.countCharacters(path);
            int lines = analyzer.countLines(path);
            int javaCount = analyzer.countWordOccurrences(path, "java");
            String longestWord = analyzer.findLongestWord(path);
            int aCount = analyzer.countCharacter(path, 'a');
            String longestLine = analyzer.findLongestLine(path);

            System.out.println("File: " + path);
            System.out.println("File content");
            System.out.print(content);
            System.out.println();
            System.out.println("Total words: " + words);
            System.out.println("Total characters: " + characters);
            System.out.println("Total lines: " + lines);
            System.out.println("Word 'java' occurrences: " + javaCount);
            System.out.println("Longest word: " + longestWord);
            System.out.println("Character 'a' count: " + aCount);
            System.out.println("Longest line: " + longestLine);

        } catch (NoSuchFileException e) {
            System.err.println("Սխալ. ֆայլը չի գտնվել՝ " + path);
            System.err.println("Ստուգեք ֆայլի անունը և ճանապարհը։");
        } catch (IOException e) {
            System.err.println("Սխալ. չհաջողվեց կարդալ ֆայլը՝ " + path);
            System.err.println("Պատճառ՝ " + e.getMessage());
        }
    }
}