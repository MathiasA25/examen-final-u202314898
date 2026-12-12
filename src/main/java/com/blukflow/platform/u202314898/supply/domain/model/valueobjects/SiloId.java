package com.blukflow.platform.u202314898.supply.domain.model.valueobjects;

public record SiloId(Long value) {

    public SiloId{
        if(value == null || value <= 0){
            throw new IllegalArgumentException("order.silo.id.invalid");
        }
    }

}
