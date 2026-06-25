package org.example.currencyconverterapp1;

import java.util.List;

public class GUIController {
    //Attributes
    private JFXGuiModelInterface model = null;


    public GUIController(JFXGuiModelInterface model) {
        this.model = model;
    }

    public void OnAction() {

    }

    public List<String> getDataSoruces() {
        List<String> modelDatasources = model.getDatasources();
        return modelDatasources;
    }

    public List<Currency> getCurrencies() {
        List<Currency> modelCurrencies = model.getData();
        return modelCurrencies;
    }
}
