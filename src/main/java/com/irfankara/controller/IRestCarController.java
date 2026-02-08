package com.irfankara.controller;

import com.irfankara.dto.DtoCar;
import com.irfankara.dto.DtoCarIU;

public interface IRestCarController {

    public RootEntity<DtoCar> saveCar(DtoCarIU dtoCarIU);
}
