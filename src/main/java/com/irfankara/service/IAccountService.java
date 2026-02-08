package com.irfankara.service;


import com.irfankara.dto.DtoAccount;
import com.irfankara.dto.DtoAccountIU;

public interface IAccountService {

    public DtoAccount saveAccount(DtoAccountIU dtoAccountIU);


}
