package q3;

import java.util.Map;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Activity {
    public Map<String, YorubaWord> lexicon = new HashMap<String, YorubaWord>();

    Activity() {
        // pre-populating the dictionary with data
        lexicon.put("mo", new YorubaWord("moh", "pronoun", "i or me"));
        lexicon.put("o", new YorubaWord("oh", "pronoun", "you or he or she or it"));
    }

    public static void main(String[] args) {
        Activity obj = new Activity();
        Scanner input = new Scanner(System.in);
        
        System.out.print("Input Sentence: ");
        String inputSentence = input.nextLine();

        // tokenization
        String[] words = inputSentence.split(" ");
        String[] tokens = new String[words.length];
        List<String> invalidTokens = new ArrayList<>();

        // lexicxal analysis
        for (int i = 0; i < words.length; i++) { 
            String word = words[i];

            // verify if token exists in the lexicon
            YorubaWord token = obj.lexicon.get(word);

            if(token == null) {
                // store invalid tokens for later error reporting
                invalidTokens.add(word);
            } else {
                tokens[i] = token.partOfSpeech();
            }
        }

        System.out.println("Post lexical analysis tokens: " + Arrays.toString(tokens));
        System.out.println("Invalid tokens: " + invalidTokens);

        // syntax validation

    }
}