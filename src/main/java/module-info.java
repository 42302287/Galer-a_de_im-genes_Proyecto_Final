module laboratorio.galeriadeimagenesfx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens laboratorio.galeriadeimagenesfx to javafx.fxml;
    exports laboratorio.galeriadeimagenesfx;
}
