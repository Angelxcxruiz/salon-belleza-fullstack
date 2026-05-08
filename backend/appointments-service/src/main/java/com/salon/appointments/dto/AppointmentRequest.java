package com.salon.appointments.dto;

import java.time.LocalDateTime;

public record AppointmentRequest(
        String clientName,
        String serviceName,
        LocalDateTime appointmentDate,
        String status,
        String userEmail
) {
}
