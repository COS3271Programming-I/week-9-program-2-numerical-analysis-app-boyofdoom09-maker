package test;
import java.util.Scanner;
import java.io.File;
public class Im {
	 public static void main(String[] args) throws Exception { {
		 String test = "C:\\Users\\Boyof\\Downloads\\randomNonsense.txt";
		  File testFile = new File(test);
		  Scanner sc = new Scanner(testFile);
	        String text = "";

	        while (sc.hasNextLine()) {
	            text += sc.nextLine() + " ";	        }

	        sc.close();
	        int letterCount = 0;
	        int wordCount = 1;
	        int sentenceCount = 0;

	        for (char c : text.toCharArray()) {
	            if (Character.isLetter(c)) letterCount++;
	            if (c == ' ') wordCount++;
	            if (c == '.' || c == '!' || c == '?') sentenceCount++;
	        }

	        if (sentenceCount == 0) sentenceCount = 1;

	        double avgLettersPerWord = (double) letterCount / wordCount;
	        avgLettersPerWord = Math.round(avgLettersPerWord * 10.0) / 10.0;

	        double avgWordsPerSentence = (double) wordCount / sentenceCount;
	        avgWordsPerSentence = Math.round(avgWordsPerSentence * 10.0) / 10.0;

	        System.out.println("Letters: " + letterCount);
	        System.out.println("Words: " + wordCount);
	        System.out.println("Sentences: " + sentenceCount);
	        System.out.println("Avg letters/word: " + avgLettersPerWord);
	        System.out.println("Avg words/sentence: " + avgWordsPerSentence);
	    }}}
    
