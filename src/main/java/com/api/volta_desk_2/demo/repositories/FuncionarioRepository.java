package com.api.volta_desk_2.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.api.volta_desk_2.demo.entities.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
}
