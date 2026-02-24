package com.projHospedagem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projHospedagem.entity.Funcionario;
import com.projHospedagem.repository.FuncionarioRepository;

@Service
public class FuncionarioService {

	private final FuncionarioRepository funcionarioRepository;

	public FuncionarioService(FuncionarioRepository funcionarioRepository) {
		this.funcionarioRepository = funcionarioRepository;
	}

	public List<Funcionario> buscarTodosFuncionario() {
		return funcionarioRepository.findAll();
	}

	public Funcionario buscarFuncionarioPorId(Long id) {
		Optional<Funcionario> funcionario = funcionarioRepository.findById(id);
		return funcionario.orElse(null);
	}

	public Funcionario salvarFuncionario(Funcionario atFuncionario) {
		return funcionarioRepository.save(atFuncionario);
	}

	public Funcionario atualizarFuncionario(Long id, Funcionario atFuncionario) {
		Optional<Funcionario> exeFuncionario = funcionarioRepository.findById(id);
		if (exeFuncionario.isPresent()) {
			(atFuncionario).setId(id);
			return funcionarioRepository.save(atFuncionario);
		} else {
			return null;
		}
	}

	public Boolean apagarFuncionario(Long id) {
		Optional<Funcionario> exeFuncionario = funcionarioRepository.findById(id);
		if (exeFuncionario.isPresent()) {
			funcionarioRepository.deleteById(id);
			return true;
		}
		return false;
	}
}