package com.irfankara.service;

import com.irfankara.dto.AuthRequest;
import com.irfankara.dto.AuthResponse;
import com.irfankara.dto.DtoUser;
import com.irfankara.dto.RefreshTokenRequest;

public interface IAuthenticationService {

    public DtoUser register(AuthRequest input);

    public AuthResponse authentication(AuthRequest input);

    public AuthResponse refreshToken(RefreshTokenRequest input);


}


