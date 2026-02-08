package com.irfankara.controller;

import com.irfankara.dto.DtoGalleristCar;
import com.irfankara.dto.DtoGalleristCarIU;

public interface IRestGalleristCarController {

    public RootEntity<DtoGalleristCar> saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);
}
