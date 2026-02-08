package com.irfankara.controller;

import com.irfankara.dto.DtoCustomer;
import com.irfankara.dto.DtoCustomerIU;

public interface IRestCustomerController {

    public RootEntity<DtoCustomer> saveCustomer(DtoCustomerIU dtoCustomerIU);
}
