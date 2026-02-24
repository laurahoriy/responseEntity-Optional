package com.projHospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projHospedagem.entity.Hospede;
import com.projHospedagem.repository.HospedeRepository;

@Service
public class HospedeService {

	private final HospedeRepository hospedeRepository;

	public HospedeService(HospedeRepository hospedeRepository) {
		this.hospedeRepository = hospedeRepository;
	}

	public List<Hospede> buscarTodosHospedes() {
		return hospedeRepository.findAll();
	}

	public Hospede buscarHospedesPorId(Long id) {
		Optional<Hospede> hospede = hospedeRepository.findById(id);
		return hospede.orElse(null);
	}

	public Hospede salvarHospede(Hospede atHospede) {
		return hospedeRepository.save(atHospede);
	}

	public Hospede atualizarHospede(Long id, Hospede atHospede) {
		Optional<Hospede> exeHospede = hospedeRepository.findById(id);
		if (exeHospede.isPresent()) {
			(atHospede).setId(id);
			return hospedeRepository.save(atHospede);
		} else {
			return null;
		}
	}

	public Boolean apagarHospede(Long id) {
		Optional<Hospede> exeHospede = hospedeRepository.findById(id);
		if (exeHospede.isPresent()) {
			hospedeRepository.deleteById(id);
			return true;
		}
		return false;
	}
}