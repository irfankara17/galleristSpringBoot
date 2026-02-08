package com.irfankara.controller.impl;

import com.irfankara.controller.IRestAccountController;
import com.irfankara.controller.RestBaseController;
import com.irfankara.controller.RootEntity;
import com.irfankara.dto.DtoAccount;
import com.irfankara.dto.DtoAccountIU;
import com.irfankara.service.IAccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/account")
public class RestAccountControllerImpl extends RestBaseController implements IRestAccountController {

   @Autowired
   private IAccountService accountService;

    @PostMapping("save")
    @Override
    public RootEntity<DtoAccount> saveAccount(@Valid @RequestBody DtoAccountIU dtoAccountIU) {
        return ok(accountService.saveAccount(dtoAccountIU ));
    }
}

