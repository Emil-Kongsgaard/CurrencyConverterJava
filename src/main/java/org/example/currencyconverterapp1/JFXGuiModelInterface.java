package org.example.currencyconverterapp1;


import java.util.List;

public interface JFXGuiModelInterface {

    public List<Currency> getData();

    public List<String> getDatasources();

    public int setDatasource(String url);

    public Currency ConvertCurrencies();

}
