package com.irfankara.controller;

import com.irfankara.dto.DtoAddress;
import com.irfankara.dto.DtoAddressIU;

public interface IRestAddressController {

    public RootEntity<DtoAddress> saveAddress(DtoAddressIU dtoAddressIU);



}
