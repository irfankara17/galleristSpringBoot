package com.irfankara.service.impl;

import com.irfankara.dto.DtoAddress;
import com.irfankara.dto.DtoGallerist;
import com.irfankara.dto.DtoGalleristIU;
import com.irfankara.exception.BaseException;
import com.irfankara.exception.ErrorMessage;
import com.irfankara.exception.MessageType;
import com.irfankara.model.Address;
import com.irfankara.model.Gallerist;
import com.irfankara.repository.AddressRepository;
import com.irfankara.repository.GalleristRepository;
import com.irfankara.service.IGalleristService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class GalleristServiceImpl implements IGalleristService {

    @Autowired
    private GalleristRepository galleristRepository;

    @Autowired
    private AddressRepository addressRepository;

    private Gallerist createGallerist(DtoGalleristIU dtoGalleristIU){

        Optional<Address> optional = addressRepository.findById(dtoGalleristIU.getAddressId());
        if (optional.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,dtoGalleristIU.getAddressId().toString()));
        }
        Gallerist gallerist = new Gallerist();
        gallerist.setCreateTime(new Date());

        BeanUtils.copyProperties(dtoGalleristIU,gallerist);
        gallerist.setAddress(optional.get());
        return gallerist;

    }


    @Override
    public DtoGallerist saveGallerist(DtoGalleristIU dtoGalleristIU) {
        DtoGallerist dtoGallerist = new DtoGallerist();
        DtoAddress dtoAddress = new DtoAddress();

        Gallerist savedGallerist = galleristRepository.save(createGallerist(dtoGalleristIU));

        BeanUtils.copyProperties(savedGallerist,dtoGallerist);
        BeanUtils.copyProperties(savedGallerist.getAddress(),dtoAddress);
        dtoGallerist.setAddress(dtoAddress);

        return dtoGallerist;
    }
}

