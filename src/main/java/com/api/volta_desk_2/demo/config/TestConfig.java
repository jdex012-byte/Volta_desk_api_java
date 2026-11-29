package com.api.volta_desk_2.demo.config;

import java.time.Instant;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import com.api.volta_desk_2.demo.entities.Chefe;
import com.api.volta_desk_2.demo.entities.Funcionario;
import com.api.volta_desk_2.demo.entities.Moto;
import com.api.volta_desk_2.demo.entities.Ocorrencia;
import com.api.volta_desk_2.demo.entities.enums.StatusOcorrencia;
import com.api.volta_desk_2.demo.repositories.ChefeRepository;
import com.api.volta_desk_2.demo.repositories.FuncionarioRepository;
import com.api.volta_desk_2.demo.repositories.MotoRepository;
import com.api.volta_desk_2.demo.repositories.OcorrenciaRepository;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

@Autowired
private ChefeRepository chefeRepository;

@Autowired
private FuncionarioRepository funcionarioRepository;

@Autowired
private MotoRepository motoRepository;

@Autowired
private OcorrenciaRepository ocorrenciaRepository;

@Override
public void run(String... args) throws Exception {
if (chefeRepository.count() > 0) {
return;
}

Chefe c1 = new Chefe(null, "Carlos Mendes", "carlos@voltadesk.com", "11999990001");
chefeRepository.save(c1);

Funcionario f1 = new Funcionario(null, "Marcos Silva", "MAT-101", "Hidraulica", c1);
Funcionario f2 = new Funcionario(null, "Rafael Costa", "MAT-102", "Eletrica", c1);
funcionarioRepository.saveAll(Arrays.asList(f1, f2));

Moto m1 = new Moto(null, "GIR-9A02", "Honda CG 160 Titan", 2024, false);
Moto m2 = new Moto(null, "VLT-4B18", "Yamaha Fazer 150", 2023, true);
motoRepository.saveAll(Arrays.asList(m1, m2));

Ocorrencia o1 = new Ocorrencia(
null,
"Vazamento na rede SABESP",
"Rompimento de tubulacao na via principal",
"Av. Industrial, 1200 - Santo Andre",
Instant.now(),
StatusOcorrencia.ATRIBUIDA
);
o1.getFuncionarios().addAll(Arrays.asList(f1, f2));
o1.getMotos().add(m1);

ocorrenciaRepository.save(o1);
}
}
