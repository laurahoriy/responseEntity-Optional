package com.projHospedagem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projHospedagem.entity.Hospede;
import com.projHospedagem.service.HospedeService;

@RestController
@RequestMapping("/Hospede")
public class HospedeController {

	@Autowired
	private HospedeService hospedeService;

	public HospedeController(HospedeService hospedeService) {
		this.hospedeService = hospedeService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Hospede> buscarHospedeId(@PathVariable Long id) {
		Hospede hospede = hospedeService.buscarHospedesPorId(id);
		if (hospede != null) {
			return ResponseEntity.ok(hospede);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Hospede>> buscarTodosHospedes() {
		List<Hospede> hospedes = hospedeService.buscarTodosHospedes();
		return ResponseEntity.ok(hospedes);
	}

	@PostMapping("/")
	public ResponseEntity<Hospede> salvarHospede(@RequestBody Hospede hospede) {
		Hospede saveHospede = hospedeService.salvarHospede(hospede);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveHospede);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Hospede> alterarHospede(@PathVariable Long id, @RequestBody Hospede hospede) {
		Hospede atualizaHospede = hospedeService.atualizarHospede(id, hospede);
		if (atualizaHospede != null) {
			return ResponseEntity.ok(atualizaHospede);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Hospede> apagarHospede(@PathVariable Long id) {
		boolean apagarHospede = hospedeService.apagarHospede(id);
		if (apagarHospede) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
