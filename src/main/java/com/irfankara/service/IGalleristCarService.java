package com.irfankara.service;

import com.irfankara.dto.DtoGalleristCar;
import com.irfankara.dto.DtoGalleristCarIU;
import com.irfankara.dto.DtoGalleristIU;

public interface IGalleristCarService {

    public DtoGalleristCar saveGalleristCar(DtoGalleristCarIU dtoGalleristCarIU);
}
