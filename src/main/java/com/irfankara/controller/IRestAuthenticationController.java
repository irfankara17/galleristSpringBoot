package com.irfankara.controller;

import com.irfankara.dto.AuthRequest;
import com.irfankara.dto.AuthResponse;
import com.irfankara.dto.DtoUser;
import com.irfankara.dto.RefreshTokenRequest;

public interface IRestAuthenticationController {

    public RootEntity<DtoUser> register(AuthRequest input);

    public RootEntity<AuthResponse> authentication(AuthRequest input);

    public RootEntity<AuthResponse> refreshToken(RefreshTokenRequest input);
}
