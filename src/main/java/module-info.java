module org.example.prog2200_snakegame_leonw {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.example.prog2200_snakegame_leonw to javafx.fxml;
    exports org.example.prog2200_snakegame_leonw;
}