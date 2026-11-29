package com.api.volta_desk_2.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.api.volta_desk_2.demo.entities.Moto;

public interface MotoRepository extends JpaRepository<Moto, Long> {
    java.util.List<Moto> findByDisponivelTrue();
}
