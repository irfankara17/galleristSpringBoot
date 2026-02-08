package com.irfankara.dto;

import com.irfankara.enums.CurrencyType;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class DtoAccountIU {

    @NonNull
    private String accountNo;

    @NonNull
    private String iban;

    @NonNull
    private BigDecimal amount;

    @NonNull
    private CurrencyType currencyType;




}

