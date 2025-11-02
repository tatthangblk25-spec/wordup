package org.tttdk.management;

import org.tttdk.entities.Word;

import java.util.Comparator;

/**
 * Comparator for Word class
 */
public class WordComparator implements Comparator<Word> {
    @Override
    public int compare(Word w1, Word w2) {
        return w1.getTarget().compareTo(w2.getTarget());
    }
}
