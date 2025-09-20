package com.example.GestaoPessoas.Controller;

import com.example.GestaoPessoas.Model.PessoaModel;
import com.example.GestaoPessoas.Service.PessoaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoa")
public class PessoaController {

    private final PessoaService pessoaService;

    @Autowired
    private PessoaController(PessoaService pessoaService){
        this.pessoaService = pessoaService;
    }

    @GetMapping
    public List<PessoaModel> listarPessoa(){
        return pessoaService.listarPessoa();
    }

    @PostMapping
    public PessoaModel salvarPessoa(@RequestBody @Valid PessoaModel pessoaModel){
        return pessoaService.salvarPessoa(pessoaModel);
    }

    @PutMapping
    public PessoaModel atualizarPessoa(@PathVariable Long id, @RequestBody PessoaModel pessoaModel){
        return pessoaService.atualizarPessoa(id, pessoaModel);
    }

    @DeleteMapping
    public void deletarPessoa(@PathVariable Long id){
        pessoaService.deletarPessoa(id);
    }
}
