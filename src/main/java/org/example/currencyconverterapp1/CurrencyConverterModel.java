package org.example.currencyconverterapp1;

import java.util.List;

public class CurrencyConverterModel implements JFXGuiModelInterface {
    private List<Currency> ListOfCurrencies ;

    private List<String> DataSources ;

    private final String DKNATBANK = "https://www.nationalbanken.dk/api/currencyratesxml?lang=en" ;

    private final String OPENEXCH = "https://openexchangerates.org/" ;

    @Override
    public List<Currency> getData() {



        return List.of();
    }

    @Override
    public List<String> getDatasources() {
        if (DataSources != null) {
            return this.DataSources;
        } else {
            DataSources.add(DKNATBANK);
            DataSources.add(OPENEXCH);
        };
        return DataSources;
    }

    @Override
    public int setDatasource(String url) {
        return 0;
    }

    @Override
    public Currency ConvertCurrencies() {
        return null;
    }
}
