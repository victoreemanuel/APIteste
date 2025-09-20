package com.example.GestaoPessoas.Service;

import com.example.GestaoPessoas.Model.PessoaModel;
import com.example.GestaoPessoas.Repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    public List<PessoaModel> listarPessoa(){
        return pessoaRepository.findAll();
    }

    public PessoaModel salvarPessoa (PessoaModel pessoaModel){
        return pessoaRepository.save(pessoaModel);
    }

    public PessoaModel atualizarPessoa (Long id, PessoaModel pessoaModel){
        pessoaModel.setId(id);
        return pessoaRepository.save(pessoaModel);
    }

    public void deletarPessoa (Long id){
        pessoaRepository.deleteById(id);
    }
}
