package com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.h2;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;

import java.util.List;
import java.util.Optional;

public interface PessoaRepositoryPort {
    PessoaBO salvar(PessoaBO pessoaBO);
    Optional<PessoaBO> buscarPorId(String id);
    List<PessoaBO> listarTodos();
}
