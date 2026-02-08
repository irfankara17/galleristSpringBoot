package com.irfankara.service.impl;

import com.irfankara.dto.*;
import com.irfankara.enums.CarStatusType;
import com.irfankara.exception.BaseException;
import com.irfankara.exception.ErrorMessage;
import com.irfankara.exception.MessageType;
import com.irfankara.model.Car;
import com.irfankara.model.Customer;
import com.irfankara.model.SaledCar;
import com.irfankara.repository.CarRepository;
import com.irfankara.repository.CustomerRepository;
import com.irfankara.repository.GalleristRepository;
import com.irfankara.repository.SaledCarRepository;
import com.irfankara.service.ICurrencyRatesService;
import com.irfankara.service.ISaledCarService;
import com.irfankara.utils.DateUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.Optional;

@Service
public class SaledCarServiceImpl implements ISaledCarService {

    @Autowired
    private SaledCarRepository saledCarRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private GalleristRepository galleristRepository;

    @Autowired
    private CarRepository carRepository;

    @Autowired
    private ICurrencyRatesService currencyRatesService;

    public BigDecimal convertCustomerAmountToUsd(Customer customer){

        CurrencyRatesResponse currencyRatesResponse =
                currencyRatesService.getCurrencyRates("06-02-2026","06-02-2026");

        BigDecimal usd = new BigDecimal(currencyRatesResponse.getItems().get(0).getUsd());

        BigDecimal customerUsdAmount = customer.getAccount().getAmount().divide(usd, 2, RoundingMode.HALF_DOWN);

        return customerUsdAmount;
    }

    public boolean checkCarStatus(Long carId){
        Optional<Car> optionalCar = carRepository.findById(carId);
        if (optionalCar.isPresent() && optionalCar.get().getCarStatusType().name().equals(CarStatusType.SALED.name())){
            return false;
        }
        return true;
    }

    public BigDecimal remainingCustomerAmount(Customer customer, Car car){
        BigDecimal customerUsdAmount = convertCustomerAmountToUsd(customer);
        BigDecimal remaingCustomerUsdAmount = customerUsdAmount.subtract(car.getPrice());

        CurrencyRatesResponse currencyRatesResponse =
                currencyRatesService.getCurrencyRates("06-02-2026","06-02-2026");
        // haftasonu olduğu için elle verdim tarihi yine.

        BigDecimal usd = new BigDecimal(currencyRatesResponse.getItems().get(0).getUsd());

       return remaingCustomerUsdAmount.multiply(usd);
    }

    public boolean checkAmount(DtoSaledCarIU dtoSaledCarIU){
        Optional<Customer> optionalCustomer = customerRepository.findById(dtoSaledCarIU.getCustomerId());
        if (optionalCustomer.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,dtoSaledCarIU.getCustomerId().toString()));
        }
        Optional<Car> optionalCar = carRepository.findById(dtoSaledCarIU.getCarId());
        if (optionalCar.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,dtoSaledCarIU.getCarId().toString()));
        }

        BigDecimal customerUsdAmount = convertCustomerAmountToUsd(optionalCustomer.get());

        if (customerUsdAmount.compareTo(optionalCar.get().getPrice()) == 0
                ||customerUsdAmount.compareTo(optionalCar.get().getPrice()) > 0 ){
            return true;
        }
        return false;
    }

    public SaledCar createSaledCar(DtoSaledCarIU dtoSaledCarIU){
        SaledCar saledCar = new SaledCar();
        saledCar.setCreateTime(new Date());

        saledCar.setCustomer(customerRepository.findById(dtoSaledCarIU.getCustomerId()).orElse(null));
        saledCar.setGallerist(galleristRepository.findById(dtoSaledCarIU.getGalleristId()).orElse(null));
        saledCar.setCar(carRepository.findById(dtoSaledCarIU.getCarId()).orElse(null));

        return saledCar;
    }

    @Override
    public DtoSaledCar buyCar(DtoSaledCarIU dtoSaledCarIU) {

        if (!checkCarStatus(dtoSaledCarIU.getCarId())){
            throw new BaseException(new ErrorMessage(MessageType.CAR_STATUS_IS_ALREADY_SALED,dtoSaledCarIU.getCarId().toString()));
        }

        if (!checkAmount(dtoSaledCarIU)){
            throw new BaseException(new ErrorMessage(MessageType.CUSTOMER_AMOUNT_IS_NOT_ENOUGH,""));
        }

        SaledCar savedSaledCar = saledCarRepository.save(createSaledCar(dtoSaledCarIU));

        Car car = savedSaledCar.getCar();
        car.setCarStatusType(CarStatusType.SALED);

        carRepository.save(car);
        Customer customer = savedSaledCar.getCustomer();
        customer.getAccount().setAmount(remainingCustomerAmount(customer,car));
        customerRepository.save(customer);

        return toDto(savedSaledCar);
    }

    public DtoSaledCar toDto(SaledCar saledCar){
        DtoSaledCar dtoSaledCar = new DtoSaledCar();
        DtoCustomer dtoCustomer = new DtoCustomer();
        DtoGallerist dtoGallerist = new DtoGallerist();
        DtoCar dtoCar = new DtoCar();

        BeanUtils.copyProperties(saledCar,dtoSaledCar);
        BeanUtils.copyProperties(saledCar.getCustomer(),dtoCustomer);
        BeanUtils.copyProperties(saledCar.getGallerist(),dtoGallerist);
        BeanUtils.copyProperties(saledCar.getCar(),dtoCar);

        dtoSaledCar.setCustomer(dtoCustomer);
        dtoSaledCar.setGallerist(dtoGallerist);
        dtoSaledCar.setCar(dtoCar);

        return dtoSaledCar;
    }
}

