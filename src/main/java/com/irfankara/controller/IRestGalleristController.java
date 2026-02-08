package com.irfankara.controller;

import com.irfankara.dto.DtoGallerist;
import com.irfankara.dto.DtoGalleristIU;

public interface IRestGalleristController {

    public RootEntity<DtoGallerist> saveGallerist(DtoGalleristIU dtoGalleristIU);
}
