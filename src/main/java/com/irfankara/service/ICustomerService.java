package com.irfankara.service;

import com.irfankara.dto.DtoCustomer;
import com.irfankara.dto.DtoCustomerIU;

public interface ICustomerService {

    public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU);
}
