package com.irfankara.controller;

import com.irfankara.dto.DtoAccount;
import com.irfankara.dto.DtoAccountIU;

public interface IRestAccountController {

    public  RootEntity<DtoAccount> saveAccount(DtoAccountIU dtoAccountIU);
}
