package org.example.currencyconverterapp1;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CurrencyConverterApplication extends Application {
    @Override
    public void start(Stage primaryStage) throws IOException {

        JFXGuiModelInterface model = new CurrencyConverterModel();

        GUIController controller= new GUIController(model);

        GUIView guiView = new GUIView(controller);

        Scene scene = new Scene(guiView);
        primaryStage.setScene(scene);
        primaryStage.setWidth(800);
        primaryStage.setHeight(600);
        primaryStage.setTitle("Currency converter");
        //primaryStage.setOnShown(event ->  loadTable(currencyTableView));
        primaryStage.show();
    }
}
