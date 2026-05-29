package com.example.hackathon.entity;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import com.example.hackathon.validate.ValidPrice;

import java.util.concurrent.locks.Condition;

@Data
public class Hotwheel {

    private Long id;

    @NotBlank(message = "Model không được để trống")
    private String model;

    @NotBlank(message = "Conllection không được để trống")
    private String collection;
    @Valid
    private Double year ;
    @Min(value = 100 , message = "Tuổi phải lớn hơn 0 ")
    private Integer years;

    @NotBlank(message = "Condition không được để trống")
    private Condition condition;

    private Boolean isDeleted = false;

    public static Hotwheel updatePatch(Long id, Hotwheel requestDTO) {
        return requestDTO;
    }
}