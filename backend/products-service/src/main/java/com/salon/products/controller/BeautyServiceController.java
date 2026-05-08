package com.salon.products.controller;

import com.salon.products.dto.BeautyServiceRequest;
import com.salon.products.dto.BeautyServiceResponse;
import com.salon.products.service.BeautyServiceService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/services")
public class BeautyServiceController {
    private final BeautyServiceService beautyServiceService;

    public BeautyServiceController(BeautyServiceService beautyServiceService) {
        this.beautyServiceService = beautyServiceService;
    }

    @GetMapping
    public List<BeautyServiceResponse> findAll() {
        return beautyServiceService.findAll();
    }

    @GetMapping("/{id}")
    public BeautyServiceResponse findById(@PathVariable Long id) {
        return beautyServiceService.findById(id);
    }

    @PostMapping
    public BeautyServiceResponse create(@RequestBody BeautyServiceRequest request) {
        return beautyServiceService.create(request);
    }

    @PutMapping("/{id}")
    public BeautyServiceResponse update(@PathVariable Long id, @RequestBody BeautyServiceRequest request) {
        return beautyServiceService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        beautyServiceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
