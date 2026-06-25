package org.example.currencyconverterapp1;

public class Currency {
    private String currencyCode;
    private String name;
    private double amount;



    public Currency ( String currencyCode,
                      String name,
                      double amount) {
        //TODO: use predefined types instead of scalars.
        this.currencyCode = currencyCode;
        this.name = name;
        this.amount = amount;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }
}
