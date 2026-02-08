package com.irfankara.dto;

import com.irfankara.model.BaseEntity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DtoGallerist extends BaseEntity {

    private String firstName;

    private String lastName;

    private DtoAddress address;

}

