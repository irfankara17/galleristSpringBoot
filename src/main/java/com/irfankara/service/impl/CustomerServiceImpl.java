package com.irfankara.service.impl;

import com.irfankara.dto.DtoAccount;
import com.irfankara.dto.DtoAddress;
import com.irfankara.dto.DtoCustomer;
import com.irfankara.dto.DtoCustomerIU;
import com.irfankara.exception.BaseException;
import com.irfankara.exception.ErrorMessage;
import com.irfankara.exception.MessageType;
import com.irfankara.model.Account;
import com.irfankara.model.Address;
import com.irfankara.model.Customer;
import com.irfankara.repository.AccountRepository;
import com.irfankara.repository.AddressRepository;
import com.irfankara.repository.CustomerRepository;
import com.irfankara.service.ICustomerService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements ICustomerService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CustomerRepository customerRepository;

    private Customer createCustomer(DtoCustomerIU dtoCustomerIU){
        Optional<Address> addressOptional = addressRepository.findById(dtoCustomerIU.getAddressId());
        if (addressOptional.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,dtoCustomerIU.getAddressId().toString()));
        }

        Optional<Account> accountOptional = accountRepository.findById(dtoCustomerIU.getAccountId());
        if (accountOptional.isEmpty()){
            throw new BaseException(new ErrorMessage(MessageType.NO_RECORD_EXIST,dtoCustomerIU.getAccountId().toString()));
        }

        Customer customer = new Customer();
        customer.setCreateTime(new Date());
        BeanUtils.copyProperties(dtoCustomerIU,customer);

        customer.setAddress(addressOptional.get());
        customer.setAccount(accountOptional.get());

        return customer;
    }

    @Override
    public DtoCustomer saveCustomer(DtoCustomerIU dtoCustomerIU) {
        DtoCustomer dtoCustomer = new DtoCustomer();
        DtoAddress dtoAddress = new DtoAddress();
        DtoAccount dtoAccount = new DtoAccount();

        Customer savedCustomer = customerRepository.save(createCustomer(dtoCustomerIU));
        BeanUtils.copyProperties(savedCustomer,dtoCustomer);

        BeanUtils.copyProperties(savedCustomer.getAddress(),dtoAddress);
        BeanUtils.copyProperties(savedCustomer.getAccount(),dtoAccount);

        dtoCustomer.setAddress(dtoAddress);
        dtoCustomer.setAccount(dtoAccount);

        return dtoCustomer;
    }
}

