package com.irfankara.controller;

import com.irfankara.dto.DtoSaledCar;
import com.irfankara.dto.DtoSaledCarIU;

public interface IRestSaledCarController {

    public RootEntity<DtoSaledCar> buyCar(DtoSaledCarIU dtoSaledCarIU);
}
