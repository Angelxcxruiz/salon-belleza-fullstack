package com.salon.appointments.service;

import com.salon.appointments.dto.AppointmentRequest;
import com.salon.appointments.dto.AppointmentResponse;
import com.salon.appointments.model.Appointment;
import com.salon.appointments.repository.AppointmentRepository;
import java.security.Principal;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;

    public AppointmentService(AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    public List<AppointmentResponse> findAll(Authentication authentication) {
        if (isAdmin(authentication)) {
            return appointmentRepository.findAll().stream().map(AppointmentResponse::from).toList();
        }
        return appointmentRepository.findByUserEmail(authentication.getName()).stream().map(AppointmentResponse::from).toList();
    }

    public AppointmentResponse findById(Long id, Authentication authentication) {
        Appointment appointment = getAuthorized(id, authentication);
        return AppointmentResponse.from(appointment);
    }

    public AppointmentResponse create(AppointmentRequest request, Principal principal, Authentication authentication) {
        Appointment appointment = new Appointment();
        apply(appointment, request);
        appointment.setUserEmail(isAdmin(authentication) && request.userEmail() != null && !request.userEmail().isBlank()
                ? request.userEmail()
                : principal.getName());
        return AppointmentResponse.from(appointmentRepository.save(appointment));
    }

    public AppointmentResponse update(Long id, AppointmentRequest request, Authentication authentication) {
        Appointment appointment = getAuthorized(id, authentication);
        apply(appointment, request);
        if (isAdmin(authentication) && request.userEmail() != null && !request.userEmail().isBlank()) {
            appointment.setUserEmail(request.userEmail());
        }
        return AppointmentResponse.from(appointmentRepository.save(appointment));
    }

    public void delete(Long id, Authentication authentication) {
        Appointment appointment = getAuthorized(id, authentication);
        appointmentRepository.delete(appointment);
    }

    private Appointment getAuthorized(Long id, Authentication authentication) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada"));
        if (!isAdmin(authentication) && !appointment.getUserEmail().equals(authentication.getName())) {
            throw new AccessDeniedException("No autorizado");
        }
        return appointment;
    }

    private void apply(Appointment appointment, AppointmentRequest request) {
        appointment.setClientName(request.clientName());
        appointment.setServiceName(request.serviceName());
        appointment.setAppointmentDate(request.appointmentDate());
        appointment.setStatus(request.status() == null || request.status().isBlank() ? "PENDING" : request.status());
    }

    private boolean isAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }
}
