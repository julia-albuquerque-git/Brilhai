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

import projeto.integrador.models.Avaliacao;
import projeto.integrador.services.AvaliacaoService;

@RestController
@RequestMapping("/avaliacao")
public class AvaliacaoController {

    @Autowired
    private AvaliacaoService avaliacaoService;

    @PostMapping("/cadastrar-avaliacao")
    public Avaliacao cadastrarAvaliacao(@RequestBody Avaliacao avaliacao) {
        return avaliacaoService.cadastrarAvaliacao(avaliacao);
    }

    @PutMapping("/atualizar-avaliacao/{id}")
    public Avaliacao atualizarAvaliacao(@PathVariable Integer id,
            @RequestBody Avaliacao avaliacao) {
        return avaliacaoService.atualizarAvaliacao(id, avaliacao);
    }

    @DeleteMapping("/deletar-avaliacao/{id}")
    public Boolean deletarAvaliacao(@PathVariable Integer id) {
        return avaliacaoService.deletarAvaliacao(id);
    }

    @GetMapping("/buscar-avaliacao/{id}")
    public Avaliacao buscarAvaliacao(@PathVariable Integer id) {
        return avaliacaoService.buscarAvaliacao(id);
    }

    @GetMapping("/listar-avaliacao")
    public List<Avaliacao> listarAvaliacao() {
        return avaliacaoService.listarAvaliacao();
    }

    @GetMapping("/contar-avaliacao")
    public Long contarAvaliacao() {
        return avaliacaoService.contarAvaliacao();
    }

}
