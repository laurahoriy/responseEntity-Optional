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

import com.projHospedagem.entity.Funcionario;
import com.projHospedagem.service.FuncionarioService;

@RestController
@RequestMapping("/Funcionario")
public class FuncionarioController {

	@Autowired
	private FuncionarioService funcionarioService;

	public FuncionarioController(FuncionarioService funcionarioService) {
		this.funcionarioService = funcionarioService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Funcionario> buscarFuncionarioId(@PathVariable Long id) {
		Funcionario funcionario = funcionarioService.buscarFuncionarioPorId(id);
		if (funcionario != null) {
			return ResponseEntity.ok(funcionario);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping("/")
	public ResponseEntity<List<Funcionario>> buscarTodosFUncionarios() {
		List<Funcionario> funcionarios = funcionarioService.buscarTodosFuncionario();
		return ResponseEntity.ok(funcionarios);
	}

	@PostMapping("/")
	public ResponseEntity<Funcionario> salvarFuncionario(@RequestBody Funcionario funcionario) {
		Funcionario saveFuncionario = funcionarioService.salvarFuncionario(funcionario);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveFuncionario);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Funcionario> alterarFuncionario(@PathVariable Long id, @RequestBody Funcionario funcionario) {
		Funcionario atualizaFuncionario = funcionarioService.atualizarFuncionario(id, funcionario);
		if (atualizaFuncionario != null) {
			return ResponseEntity.ok(atualizaFuncionario);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Funcionario> apagarFuncionario(@PathVariable Long id) {
		boolean apagarFuncionario = funcionarioService.apagarFuncionario(id);
		if (apagarFuncionario) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}