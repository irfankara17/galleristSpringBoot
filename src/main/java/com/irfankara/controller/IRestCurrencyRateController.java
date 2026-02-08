package com.irfankara.controller;

import com.irfankara.dto.CurrencyRatesResponse;

import javax.swing.plaf.PanelUI;

public interface IRestCurrencyRateController {

    public RootEntity<CurrencyRatesResponse> getCurrencyRates(String startDate, String endDate);
}
