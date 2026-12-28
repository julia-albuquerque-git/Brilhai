package projeto.integrador.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import projeto.integrador.models.Contratacao;
import projeto.integrador.services.ContratacaoService;

@RestController
@RequestMapping("/contratacao")
public class ContratacaoController {

    @Autowired
    private ContratacaoService contratacaoService;

    @PostMapping("/cadastrar-contratacao")
    public Contratacao cadastrarContratacao(@RequestBody Contratacao contratacao) {
        return contratacaoService.cadastrarContratacao(contratacao);
    }

    @PutMapping("/atualizar-contratacao/{id}")
    public Contratacao atualizarContratacao(@PathVariable Integer id,
            @RequestBody Contratacao contratacao) {
        return contratacaoService.atualizarContratacao(id, contratacao);
    }

    @DeleteMapping("/deletar-contratacao/{id}")
    public Boolean deletarContratacao(@PathVariable Integer id) {
        return contratacaoService.deletarContratacao(id);
    }

    @GetMapping("/buscar-contratacao/{id}")
    public Contratacao buscarContratacao(@PathVariable Integer id) {
        return contratacaoService.buscarContratacao(id);
    }

    @GetMapping("/listar-contratacao")
    public List<Contratacao> listarContratacao() {
        return contratacaoService.listarContratacao();
    }

    @GetMapping("/contar-contratacao")
    public Long contarContratacao() {
        return contratacaoService.contarContratacao();
    }

}