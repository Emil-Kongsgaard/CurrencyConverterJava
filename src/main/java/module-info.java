module org.example.currencyconverterapp1 {
    requires javafx.controls;

    requires org.controlsfx.controls;

    opens org.example.currencyconverterapp1 to javafx.fxml; //what to do when not using fxml?
    exports org.example.currencyconverterapp1;
}