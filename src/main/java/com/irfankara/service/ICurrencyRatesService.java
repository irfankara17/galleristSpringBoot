package com.irfankara.service;

import com.irfankara.dto.CurrencyRatesResponse;

public interface ICurrencyRatesService {

    public CurrencyRatesResponse getCurrencyRates(String startDate , String endDate);

}
