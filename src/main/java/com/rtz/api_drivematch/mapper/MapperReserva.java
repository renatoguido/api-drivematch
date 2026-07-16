package com.rtz.api_drivematch.mapper;

import com.rtz.api_drivematch.dto.reserva.ReservaRequestDTO;
import com.rtz.api_drivematch.dto.reserva.ReservaResponseDTO;
import com.rtz.api_drivematch.entity.Reserva;

public class MapperReserva {

    public Reserva toEntity(ReservaRequestDTO dto){
        Reserva reserva = new Reserva();

        reserva.setDataReserva(dto.getDataReserva());
        reserva.setHoraReserva(dto.getHoraReserva());
        reserva.setStatusReserva(dto.getStatusReserva());

        return reserva;
    }

    public ReservaResponseDTO toResponse(Reserva reserva){
        ReservaResponseDTO dto = new ReservaResponseDTO();

        dto.setId(reserva.getId());
        dto.setDataReserva(reserva.getDataReserva());
        dto.setHoraReserva(reserva.getHoraReserva());
        dto.setStatusReserva(reserva.getStatusReserva());

        return dto;
    }
}
