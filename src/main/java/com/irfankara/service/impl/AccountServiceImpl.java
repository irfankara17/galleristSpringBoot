package com.irfankara.service.impl;

import com.irfankara.dto.DtoAccount;
import com.irfankara.dto.DtoAccountIU;
import com.irfankara.model.Account;
import com.irfankara.repository.AccountRepository;
import com.irfankara.service.IAccountService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AccountServiceImpl implements IAccountService {

    @Autowired
    private AccountRepository accountRepository;

    private Account createAccount(DtoAccountIU dtoAccountIU){
        Account account = new Account();
        account.setCreateTime(new Date());

        BeanUtils.copyProperties(dtoAccountIU,account);
        return account;
    }


    @Override
    public DtoAccount saveAccount(DtoAccountIU dtoAccountIU) {
        DtoAccount dtoAccount = new DtoAccount();

        Account account= createAccount(dtoAccountIU);
        Account saveAccount = accountRepository.save(account);

        BeanUtils.copyProperties(saveAccount,dtoAccount);
        return dtoAccount;
    }
}

