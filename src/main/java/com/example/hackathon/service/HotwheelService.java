package com.example.hackathon.service;

import com.example.hackathon.entity.Hotwheel;
import jakarta.validation.Valid;

public interface HotwheelService {

    String create(Hotwheel hotwheel);

    Hotwheel findById(Long id);

    Hotwheel updatePut(Long id, @Valid Hotwheel requestDTO);

    void delete(Long id);
}