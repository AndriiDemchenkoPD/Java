package com.example.order.model;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class Clothing extends Product {
    private String size;
    private String material;

    @Override
    public String getCategory() {
        return "Clothing";
    }
}