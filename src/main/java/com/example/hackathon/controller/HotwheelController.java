package com.example.hackathon.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.hackathon.entity.Hotwheel;
import com.example.hackathon.service.HotwheelService;

@RestController
@RequestMapping("/api/v1/hotwheels")
@RequiredArgsConstructor
@Slf4j
public class HotwheelController {

    private final HotwheelService productService;
    private final HotwheelService hotwheelService;

    @PostMapping
    public String create(
            @Valid @RequestBody Hotwheel product) {

        log.info("Create hotwheel");

        return productService.create(product);
    }

    @GetMapping("/{id}")
    public Hotwheel findById(
            @PathVariable Long id) {

        log.info("Find product by id");

        return productService.findById(id);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Hotwheel> updatePut(
            @PathVariable Long id,
            @Valid @RequestBody Hotwheel requestDTO) {
        return ResponseEntity.ok(hotwheelService.updatePut(id, requestDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Hotwheel> updatePatch(
            @PathVariable Long id,
            @RequestBody Hotwheel requestDTO) {
        return ResponseEntity.ok(Hotwheel.updatePatch(id, requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        hotwheelService.delete(id);
        return ResponseEntity.ok("Xóa thông tin xe thành công (Soft Delete).");
    }
}