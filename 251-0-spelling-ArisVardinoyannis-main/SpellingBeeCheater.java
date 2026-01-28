
/**
 * This program is a "cheater" for the New York Times Spelling Bee puzzle.
 */

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import java.util.Vector;

public class SpellingBeeCheater {

    // `words` is a vector (a linked list) of strings (i.e., words) from the
    // dictionary
    private Vector<String> words;

    /**
     * Constructor for SpellingBeeCheater. This function is automatically called
     * whenever a new instance of SpellingBeeCheater is created.
     * is created.
     */
    public SpellingBeeCheater() {
        // initialize the word list
        words = new Vector<String>();
    }

    /**
     * Read in the dictionary file and store the words in the `words` vector.
     */
    public void readDictionaryFile() {
        try {
            // Read in the dictionary file
            // FileInputStream fis = new FileInputStream(new
            // File(this.getClass().getResource(dictionaryFile).getFile()));
            FileInputStream fis = new FileInputStream("resources/wordlist.10000");
            Scanner sc = new Scanner(fis);
            while (sc.hasNextLine()) {
                String word = sc.nextLine();
                words.add(word);
            }
            sc.close();
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * Returns true if the word uses the center letter.
     * 
     * @param word    the word being checked
     * @param letters the letters (the first of which is the center letter)
     * @return true iff the word uses the center letter
     */
    public boolean doesWordUseCenterLetter(String word, String letters) {
     // The center letter is the first letter in 'letters'
        String centerLetter = letters.substring(0, 1);
        return word.contains(centerLetter);
    }

    /**
     * Returns true if the word only uses the letters in the list of allowed
     * letters.
     * 
     * @param word    the word being checked
     * @param letters the allowed letters
     * @return true iff the word only uses the letters in the list of allowed
     *         letters
     */
    public boolean doesWordUseOnlyTheseLetters(String word, String letters) {
        // Iterate through each letter in 'word'
        for (int i = 0; i < word.length(); i++) {
            String letter = word.substring(i, i + 1);
            // Check if the letter is in the 'letters' string
            if (!letters.contains(letter)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Here's where the magic happens!
     * 
     * This function takes in letters and finds all words that match.
     * 
     * @param letters the letters belonging to this puzzle
     * @return a vector of words that match the puzzle
     */
    public Vector<String> findWords(String letters) {
        Vector<String> matchingWords = new Vector<String>();

        // iterate through all the words in the dictionary
        for (String word : words) {
            // for each `word`, check that it uses the center letter and only uses the
            // allowed letters
            if (doesWordUseOnlyTheseLetters(word, letters) && doesWordUseCenterLetter(word, letters)) {
                // great! it's a match, so add it to the list of matching words
                matchingWords.add(word);
            }
        }

        sortByLength(matchingWords);
        return matchingWords;
    }

    /**
     * Don't worry about understanding this function. But if you're curious, it
     * sorts the vector of matches by length.
     */
    private void sortByLength(Vector<String> matches) {
        Comparator<String> lengthComparator = new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return Integer.compare(s1.length(), s2.length());
            }
        };
        Collections.sort(matches, lengthComparator);
    }

    /**
     * As with C++, the program starts executing in the `main` function
     */
    public static void main(String[] args) {
        System.out.println("Spelling Bee Cheater.  Shame on you for running this program.\n\n");

        String letters;
        // loop until the user enters 7 letters
        for (;;) {
            System.out.println("What are today's letters? (enter 7 letters, no spaces)");
            System.out.println("Please enter the center letter first.");
            letters = System.console().readLine(); // read from standard input (i.e., the keyboard)
            letters = letters.toLowerCase(); // convert to lower case
            if (letters.length() == 7) {
                // great, the user did what we want them to, so let's break out of the loop
                break;
            } else {
                System.out.println("You entered " + letters.length() + " letters.  Please enter 7 letters.");
            }
        }

        // ok, when we get here, that means that letters is 7 characters long

        // create a new instance of SpellingBeeCheater
        SpellingBeeCheater spellingBeeCheater = new SpellingBeeCheater();
        spellingBeeCheater.readDictionaryFile();

        // solve the puzzle!
        Vector<String> matchingWords = spellingBeeCheater.findWords(letters);

        // print out the results
        System.out.println("Here are the words that match:");
        // iterate over all the matching words and print them out
        for (String word : matchingWords) {
            System.out.println("\t" + word); // \t is the "tab" character
        }
    }

}
