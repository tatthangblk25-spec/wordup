module english.learning.app {
    requires transitive javafx.graphics;
    requires javafx.fxml;
    requires javafx.controls;
    requires javafx.web;
    requires java.sql;
    requires java.logging;
    requires freetts;
    requires jlayer;

    opens org.tttdk to javafx.fxml;
    opens org.tttdk.controllers to javafx.fxml;
    exports org.tttdk;
    exports org.tttdk.entities;
    exports org.tttdk.management;
    exports org.tttdk.game.GuessWord;
    exports org.tttdk.utils;
}