package org.tttdk.management;

import org.tttdk.entities.Word;

import java.util.List;

interface IDictionaryManagement {
    List<Word> getSearchResultList();

    String dictionaryLookup(String wordTarget);

    void dictionarySearcher(String wordTarget); // save Search results to List

    boolean wordExist(String wordTarget);

    void addToDictionary(String wordTarget, String wordExplain);

    boolean removeFromDictionary(String wordTarget); // boolean for if removed successfully

    void updateInDictionary(String wordTarget, String wordExplain);
}
