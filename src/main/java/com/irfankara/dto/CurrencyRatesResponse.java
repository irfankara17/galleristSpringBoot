package com.irfankara.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CurrencyRatesResponse {

    private Integer totalCount;

    private List<CurrencyRatesItems> items;



}