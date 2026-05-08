package com.salon.appointments.dto;

import com.salon.appointments.model.Appointment;
import java.time.LocalDateTime;

public record AppointmentResponse(
        Long id,
        String clientName,
        String serviceName,
        LocalDateTime appointmentDate,
        String status,
        String userEmail
) {
    public static AppointmentResponse from(Appointment appointment) {
        return new AppointmentResponse(
                appointment.getId(),
                appointment.getClientName(),
                appointment.getServiceName(),
                appointment.getAppointmentDate(),
                appointment.getStatus(),
                appointment.getUserEmail()
        );
    }
}
