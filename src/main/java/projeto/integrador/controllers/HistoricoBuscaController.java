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

import projeto.integrador.models.HistoricoBusca;
import projeto.integrador.services.HistoricoBuscaService;

@RestController
@RequestMapping("/historicobusca")
public class HistoricoBuscaController {

    @Autowired
    private HistoricoBuscaService historicoBuscaService;

    @PostMapping("/cadastrar-historicobusca")
    public HistoricoBusca cadastrarHistoricoBusca(@RequestBody HistoricoBusca historicoBusca) {
        return historicoBuscaService.cadastrarHistoricoBusca(historicoBusca);
    }

    @PutMapping("/atualizar-historicobusca/{id}")
    public HistoricoBusca atualizarHistoricoBusca(@PathVariable Integer id,
            @RequestBody HistoricoBusca historicoBusca) {
        return historicoBuscaService.atualizarHistoricoBusca(id, historicoBusca);
    }

    @DeleteMapping("/deletar-historicobusca/{id}")
    public Boolean deletarHistoricoBusca(@PathVariable Integer id) {
        return historicoBuscaService.deletarHistoricoBusca(id);
    }

    @GetMapping("/buscar-historicobusca/{id}")
    public HistoricoBusca buscarHistoricoBusca(@PathVariable Integer id) {
        return historicoBuscaService.buscarHistoricoBusca(id);
    }

    @GetMapping("/listar-historicobusca")
    public List<HistoricoBusca> listarHistoricoBusca() {
        return historicoBuscaService.listarHistoricoBusca();
    }

    @GetMapping("/contar-historicobusca")
    public Long contarHistoricoBusca() {
        return historicoBuscaService.contarHistoricoBusca();
    }

}
