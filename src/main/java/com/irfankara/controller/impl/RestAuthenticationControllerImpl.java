package com.irfankara.controller.impl;

import com.irfankara.controller.IRestAuthenticationController;
import com.irfankara.controller.RestBaseController;
import com.irfankara.controller.RootEntity;
import com.irfankara.dto.AuthRequest;
import com.irfankara.dto.AuthResponse;
import com.irfankara.dto.DtoUser;
import com.irfankara.dto.RefreshTokenRequest;
import com.irfankara.service.IAuthenticationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestAuthenticationControllerImpl extends RestBaseController implements IRestAuthenticationController {

    @Autowired
    private IAuthenticationService iAuthenticationService;

    @PostMapping("/register")
    @Override
    public RootEntity<DtoUser> register(@Valid @RequestBody AuthRequest input) {
        return ok(iAuthenticationService.register(input));
    }

    @PostMapping("/authenticate")
    @Override
    public RootEntity<AuthResponse> authentication(@Valid @RequestBody AuthRequest input) {
        return ok(iAuthenticationService.authentication(input));
    }

    @PostMapping("/refreshToken")
    @Override
    public RootEntity<AuthResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest input) {
        return ok(iAuthenticationService.refreshToken(input));
    }
}

