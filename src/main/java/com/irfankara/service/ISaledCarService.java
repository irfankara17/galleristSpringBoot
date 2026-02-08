package com.irfankara.service;

import com.irfankara.dto.DtoSaledCar;
import com.irfankara.dto.DtoSaledCarIU;

public interface ISaledCarService {

    public DtoSaledCar buyCar(DtoSaledCarIU dtoSaledCarIU);
}
