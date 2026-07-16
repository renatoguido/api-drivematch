package com.rtz.api_drivematch.dto.reserva;

import com.rtz.api_drivematch.enums.StatusReserva;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservaRequestDTO {
    private LocalDate dataReserva;
    private LocalTime horaReserva;
    private StatusReserva statusReserva;
}
