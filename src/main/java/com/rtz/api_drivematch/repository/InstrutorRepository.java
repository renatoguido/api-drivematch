package com.rtz.api_drivematch.repository;

import com.rtz.api_drivematch.entity.Instrutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstrutorRepository extends CrudRepository<Instrutor, Long> {
}
