package org.tttdk.controllers;

import org.tttdk.DictionaryApplication;
import org.tttdk.entities.Word;
import org.tttdk.management.FavoriteWords;
import org.tttdk.management.SearchHistory;

public class HistoryController extends SearcherController {
    @Override
    public void updateAutocompleteList() {
        autocompleteWordList.clear();
        autocompleteWordList.addAll(SearchHistory.getSearchHistory().reversed());
        autocompleteList.setItems(autocompleteWordList);
    }

    @Override
    public void onAutocompleteListClick() {
        String target = autocompleteList.getSelectionModel().getSelectedItem();
        if (target == null) {
            return;
        }

        if (FavoriteWords.inFavorites(target)) {
            favoriteButton.setImage(starFilledImage);
        } else {
            favoriteButton.setImage(starImage);
        }

        Word word = DictionaryApplication.dictionary.dictionaryLookupWord(target);

        wordTargetLabel.setText(word.getTarget());

        wordExplainView.getEngine().loadContent(word.getExplain(), "text/html");
    }
}
