package com.example.hackathon.service.impl;

import org.springframework.stereotype.Service;

import com.example.hackathon.entity.Hotwheel;
import com.example.hackathon.service.HotwheelService;

@Service
public class HotwheelServiceImpl implements HotwheelService {

    @Override
    public String create(Hotwheel hotwheel) {

        return "Create success";
    }

    @Override
    public Hotwheel findById(Long id) {

        if (id == null || id <= 0) {
            throw new RuntimeException("Không tìm thấy xe");
        }

        Hotwheel hotwheel = new Hotwheel();

        hotwheel.setId(id);
        hotwheel.setModel("Collector");
        hotwheel.setYear(100.0);

        return hotwheel;
    }

    @Override
    public Hotwheel updatePut(Long id, Hotwheel requestDTO) {
        return null;
    }

    @Override
    public void delete(Long id) {

    }
}