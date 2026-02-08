package com.irfankara.controller.impl;

import com.irfankara.controller.IRestCurrencyRateController;
import com.irfankara.controller.RestBaseController;
import com.irfankara.controller.RootEntity;
import com.irfankara.dto.CurrencyRatesResponse;
import com.irfankara.service.ICurrencyRatesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api")
public class RestCurrencyRateControllerImpl extends RestBaseController implements IRestCurrencyRateController {

    @Autowired
    private ICurrencyRatesService currencyRatesService;

    @GetMapping("/currency-rates")
    @Override
    public RootEntity<CurrencyRatesResponse> getCurrencyRates(
            @RequestParam("startDate")String startDate, @RequestParam("endDate")String endDate) {
        return ok(currencyRatesService.getCurrencyRates(startDate,endDate));
    }
}

