package enzaman;

import java.util.ArrayList;

public class TextSummarizer {
    private String[] conjunctions = {
        "ve", "veya", "ama", "fakat", "ancak", "lakin",
        "ki", "da", "de", "ile", "ya", "hem", "ne", "cunku", "çünkü"
    };

    public String summarize(String text) {
        if (text == null || text.trim().length() == 0) {
            return "Özet: Metin girilmedi.";
        }

        ArrayList<String> sentences = splitSentences(text);
        if (sentences.size() == 0) {
            return "Özet: " + text.trim();
        }

        String first = sentences.get(0).trim();
        String last = sentences.get(sentences.size() - 1).trim();

        if (sentences.size() == 1) {
            return "Özet: " + first;
        }

        return "Özet: " + first + " " + last;
    }
    public String findMostFrequentWord(String text) { //Eğer ilk ve son cümle alakasızsa burdan daha iyi bir fikir edinebilmek için eklendi
        if (text == null || text.trim().length() == 0) {
            return null;
        }

        String cleanText = cleanPunctuation(text.toLowerCase());
        String[] words = cleanText.split(" ");

        ArrayList<String> uniqueWords = new ArrayList<>();
        ArrayList<Integer> counts = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            String word = words[i].trim();

            if (word.length() == 0 || isConjunction(word)) {
                continue;
            }

            int index = uniqueWords.indexOf(word);
            if (index == -1) {
                uniqueWords.add(word);
                counts.add(1);
            } else {
                int currentCount = counts.get(index);
                counts.set(index, currentCount + 1);
            }
        }

        if (uniqueWords.size() == 0) {
            return null;
        }

        int maxIndex = 0;
        for (int i = 1; i < counts.size(); i++) {
            if (counts.get(i) > counts.get(maxIndex)) {
                maxIndex = i;
            }
        }

        return uniqueWords.get(maxIndex);
    }

    private ArrayList<String> splitSentences(String text) {
        ArrayList<String> sentences = new ArrayList<>();
        int start = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c == '.' || c == '!' || c == '?') {
                String sentence = text.substring(start, i + 1).trim();
                if (sentence.length() > 0) {
                    sentences.add(sentence);
                }
                start = i + 1;
            }
        }

        return sentences;
    }
    private String cleanPunctuation(String text) {
        String[] marks = {".", ",", "!", "?", ";", ":", "\"", "'", "(", ")", "-"};
        String result = text;

        for (int i = 0; i < marks.length; i++) {
            result = result.replace(marks[i], " ");
        }

        return result;
    }

    private boolean isConjunction(String word) {
        for (int i = 0; i < conjunctions.length; i++) {
            if (conjunctions[i].equals(word)) {
                return true;
            }
        }
        return false;
    }
}
