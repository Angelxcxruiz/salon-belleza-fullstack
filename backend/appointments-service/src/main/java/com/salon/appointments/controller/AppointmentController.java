package com.salon.appointments.controller;

import com.salon.appointments.dto.AppointmentRequest;
import com.salon.appointments.dto.AppointmentResponse;
import com.salon.appointments.service.AppointmentService;
import java.security.Principal;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {
    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public List<AppointmentResponse> findAll(Authentication authentication) {
        return appointmentService.findAll(authentication);
    }

    @GetMapping("/{id}")
    public AppointmentResponse findById(@PathVariable Long id, Authentication authentication) {
        return appointmentService.findById(id, authentication);
    }

    @PostMapping
    public AppointmentResponse create(@RequestBody AppointmentRequest request, Principal principal, Authentication authentication) {
        return appointmentService.create(request, principal, authentication);
    }

    @PutMapping("/{id}")
    public AppointmentResponse update(@PathVariable Long id, @RequestBody AppointmentRequest request, Authentication authentication) {
        return appointmentService.update(id, request, authentication);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id, Authentication authentication) {
        appointmentService.delete(id, authentication);
        return ResponseEntity.noContent().build();
    }
}
