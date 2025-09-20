package com.example.GestaoPessoas.Repository;

import com.example.GestaoPessoas.Model.PessoaModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PessoaRepository extends JpaRepository<PessoaModel, Long> {
}
