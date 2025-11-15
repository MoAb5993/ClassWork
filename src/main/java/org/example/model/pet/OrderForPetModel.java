package org.example.model.pet;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;


@Getter
@Setter
public class OrderForPetModel {
    private Integer id;
    private Integer petId;
    private Integer quantity;
    private Date shipDate;
    private String status;
    private boolean complete;
}
