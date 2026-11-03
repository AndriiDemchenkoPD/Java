package com.example.order.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class Electronics extends Product {
    private int warrantyMonths;
    private String voltage;

    @Override
    public String getCategory() {
        return "Electronics";
    }
}