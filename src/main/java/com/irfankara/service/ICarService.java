package com.irfankara.service;

import com.irfankara.dto.DtoCar;
import com.irfankara.dto.DtoCarIU;

public interface ICarService {

    public DtoCar saveCar(DtoCarIU dtoCarIU);

}
