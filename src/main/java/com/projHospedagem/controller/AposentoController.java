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

import com.projHospedagem.entity.Aposento;
import com.projHospedagem.service.AposentoService;

@RestController
@RequestMapping("/Aposento")
public class AposentoController {

	@Autowired
	private AposentoService aposentoService;

	public AposentoController(AposentoService aposentoService) {
		this.aposentoService = aposentoService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Aposento> buscarAposentoId(@PathVariable Long id) {
		Aposento aposento = aposentoService.buscarAposentosPorId(id);
		if (aposento != null) {
			return ResponseEntity.ok(aposento);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Aposento>> buscarTodosAposentos() {
		List<Aposento> aposentos = aposentoService.buscarTodosAposentos();
		return ResponseEntity.ok(aposentos);
	}

	@PostMapping("/")
	public ResponseEntity<Aposento> salvarAposento(@RequestBody Aposento aposento) {
		Aposento saveAposento = aposentoService.salvarAposento(aposento);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveAposento);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Aposento> alterarAposento(@PathVariable Long id, @RequestBody Aposento aposento) {
		Aposento atualizaAposento = aposentoService.atualizarAposento(id, aposento);
		if (atualizaAposento != null) {
			return ResponseEntity.ok(atualizaAposento);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Aposento> apagarAposento(@PathVariable Long id) {
		boolean apagarAposento = aposentoService.apagarAposento(id);
		if (apagarAposento) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}