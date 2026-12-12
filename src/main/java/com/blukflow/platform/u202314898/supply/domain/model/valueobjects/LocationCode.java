package com.blukflow.platform.u202314898.supply.domain.model.valueobjects;

public record LocationCode(String value) {

    public LocationCode{
        if(value == null || value.isBlank()){
            throw new IllegalArgumentException("silo.location.required");
        }
    }

}
