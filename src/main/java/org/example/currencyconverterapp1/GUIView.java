package org.example.currencyconverterapp1;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.List;


public class GUIView extends VBox {
    private final GUIController controller;

    private ChoiceBox<String> dataSource;

    private TableView<Currency> currencyTableView;


    protected GUIView(GUIController controller) {
        this.controller = controller;
        setView();
        showDataSources();
        showCurrencies();

    }

    private void setView() {

        Label changeDataSource = new Label("Data Source: ");
        this.dataSource = new ChoiceBox<String>();
        Button refreshData = new Button("Refresh data");
        refreshData.setOnAction((ActionEvent action) -> {
            showCurrencies();
        });

        HBox topControls = new HBox();
        VBox.setMargin(topControls, new Insets(10.0d));
        topControls.getChildren().addAll(changeDataSource, dataSource, refreshData);
        topControls.setSpacing(10.0d);
        topControls.setAlignment(Pos.TOP_RIGHT);
        topControls.setPadding(new Insets(10d));

        Separator topSep = new Separator();

        TextField sourceAmount = new TextField("Only number are allowed here");
        ChoiceBox<String> sourceCurrencyCode = new ChoiceBox<String>();

        TextField targetAmount = new TextField("Only number allowed here");
        ChoiceBox<String> targetCurrencyCode = new ChoiceBox<String>();

        HBox mainControls = new HBox(sourceAmount, sourceCurrencyCode, targetAmount, targetCurrencyCode);
        VBox.setMargin(mainControls, new Insets(10.0d));
        mainControls.setSpacing(10.0d);
        mainControls.setAlignment(Pos.CENTER);
        mainControls.setPadding(new Insets(10));

        this.currencyTableView = new TableView<>();

        currencyTableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        VBox.setMargin(currencyTableView, new Insets(0.0d, 10.0d, 10.0d, 10.0d));
        VBox.setVgrow(currencyTableView, Priority.ALWAYS);

        TableColumn<Currency, String> lastNameCol = new TableColumn<>("Currency");
        lastNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Currency, String> firstNameCol = new TableColumn<>("Amount");
        firstNameCol.setCellValueFactory(new PropertyValueFactory<>("amount"));

        currencyTableView.getColumns().addAll(lastNameCol, firstNameCol);

        Separator bottomSep = new Separator();

        HBox bottomControls = new HBox();
        bottomControls.setAlignment(Pos.BOTTOM_RIGHT);
        VBox.setMargin(bottomControls, new Insets(10.0d));

        Button btnClose = new Button("Close");
        btnClose.setOnAction((ActionEvent event) -> {
            Platform.exit();
        });

        bottomControls.getChildren().add(btnClose);

        this.getChildren().addAll(
                topControls,
                topSep,
                mainControls,
                currencyTableView,
                bottomSep,
                bottomControls
        );

    }

    private void showCurrencies() {

        List<Currency> modelCurrencies = controller.getCurrencies();

        modelCurrencies.forEach(currency -> {
            this.currencyTableView.getItems().add(currency);
        });
    }

    private void showDataSources() {

        List<String> datasource = controller.getDataSoruces();

        for (int i = 0; i < datasource.size(); i++) {
            this.dataSource.getItems().add(datasource.get(i));
        }

    }
}
