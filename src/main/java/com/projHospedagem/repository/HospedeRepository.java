package com.projHospedagem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.projHospedagem.entity.Hospede;


@Repository
public interface HospedeRepository extends JpaRepository<Hospede, Long> {}
