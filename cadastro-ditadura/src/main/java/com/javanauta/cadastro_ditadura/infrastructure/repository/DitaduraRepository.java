package com.javanauta.cadastro_ditadura.infrastructure.repository;

import com.javanauta.cadastro_ditadura.infrastructure.entitys.Ditadura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface DitaduraRepository extends JpaRepository<Ditadura, Integer> {

    Optional<Ditadura> findByNome(String nome);

    @Transactional
    void deleteByNome(String nome);
}
