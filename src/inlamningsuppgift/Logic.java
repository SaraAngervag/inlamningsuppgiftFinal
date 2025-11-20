package inlamningsuppgift;

import java.util.ArrayList;
import java.util.List;

public class Logic {

    private int lineCount;
    private int charCount;
    private int wordCount;
    private ArrayList<String> longestWord;
    private boolean stopRequested;

    public Logic() {
        this.lineCount = 0;
        this.charCount = 0;
        this.wordCount = 0;
        this.longestWord = new ArrayList<>();
        this.stopRequested = false;
    }

    public void processLine(String line) {
        if (line.equalsIgnoreCase("stop")) { // Rad = 'stop' (skiftlägesokänsligt).
            stopRequested = true;
        } else {
            String trimmed = line.trim(); // Tar bort blanksteg i början och slutet av raden.
            if (!trimmed.isEmpty()) { // Tomma rader eller rader som bara innehåller white-spaces räknas inte.
                lineCount++;

                String noSpaces = line.replaceAll("\\s+", ""); // Tar bort alla white-spaces.
                charCount += noSpaces.length();
            }
            String[] words = trimmed.split("\\s+"); // Delar strängen i ord baserat på ett eller flera mellanslag.
            for (String word : words) { // Loopar igenom alla ord.
                if (word.matches(".*[a-zA-ZåäöÅÄÖ].*")) { // Räknar ord som innehåller minst en bokstav.
                    wordCount++;

                    String cleanWord = word.replaceAll("[^a-zA-ZåäöÅÄÖ]", ""); // Allt som matchar tas bort (allt som inte är bokstäver).
                    String lowerCaseWord = cleanWord.toLowerCase(); // Omvandlar till små bokstäver (skiftlägesokänslig).

                    if (longestWord.isEmpty() || lowerCaseWord.length() > longestWord.get(0).length()) { // Om listan är tom eller om ordet är längre än det tidigare längsta ordet (0 är första platsen i listan).
                        longestWord.clear(); // Rensar listan.
                        longestWord.add(lowerCaseWord); // Lägger in det nya längsta ordet.
                    } else if (lowerCaseWord.length() == longestWord.get(0).length() && !longestWord.contains(lowerCaseWord)) { // Ordet är lika långt som det som finns i listan samt att ordet inte redan finns i listan.
                        longestWord.add(lowerCaseWord); // Ordet läggs till.
                    }
                }
            }
        }

    }

    public boolean stopRequested() {
        return stopRequested;
    }

    public int getLineCount() {
        return lineCount;
    }

    public int getCharCount() {
        return charCount;
    }

    public int getWordCount() {
        return wordCount;
    }

    public String getLongestWord() {
        return String.join(", ", longestWord); // Slår ihop flera strängar till en, separerade med kommatecken.
    }
}
