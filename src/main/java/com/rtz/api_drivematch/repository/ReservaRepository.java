package com.rtz.api_drivematch.repository;

import com.rtz.api_drivematch.entity.Reserva;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ReservaRepository extends CrudRepository<Reserva, Long> {
}
