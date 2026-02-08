package com.irfankara.service;

import com.irfankara.dto.DtoAddress;
import com.irfankara.dto.DtoAddressIU;

public interface IAddressService {

   public DtoAddress saveAddress(DtoAddressIU dtoAddressIU);
}
