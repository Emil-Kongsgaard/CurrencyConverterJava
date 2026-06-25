package org.example.currencyconverterapp1;

public class ExchangeRatesFact {
    private DKNationalBank nationalBankOfDenmark ;

    public DKNationalBank getNationalBankOfDenmark() {
        if (nationalBankOfDenmark == null) {
            nationalBankOfDenmark = new DKNationalBank() ;
        }
        return nationalBankOfDenmark ;
    }
}
