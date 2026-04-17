package com.fag.lucasmartins.arquitetura_software.application.ports.in.service;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;

import java.util.List;
import java.util.Optional;

public interface PessoaServicePort {
    PessoaBO salvar(PessoaBO pessoaBO);
    Optional<PessoaBO> buscarPorId(String id);
    List<PessoaBO> listarTodos();
}
