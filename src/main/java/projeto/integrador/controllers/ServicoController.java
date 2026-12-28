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

import projeto.integrador.models.Servico;
import projeto.integrador.services.ServicoService;

@RestController
@RequestMapping("/servico")
public class ServicoController {

    @Autowired
    private ServicoService servicoService;

    @PostMapping("/cadastrar-servico")
    public Servico cadastrarServico(@RequestBody Servico servico) {
        return servicoService.cadastrarServico(servico);
    }

    @PutMapping("/atualizar-servico/{id}")
    public Servico atualizarServico(@PathVariable Integer id,
            @RequestBody Servico servico) {
        return servicoService.atualizarServico(id, servico);
    }

    @DeleteMapping("/deletar-servico/{id}")
    public Boolean deletarServico(@PathVariable Integer id) {
        return servicoService.deletarServico(id);
    }

    @GetMapping("/buscar-servico/{id}")
    public Servico buscarServico(@PathVariable Integer id) {
        return servicoService.buscarServico(id);
    }

    @GetMapping("/listar-servico")
    public List<Servico> listarServico() {
        return servicoService.listarServico();
    }

    @GetMapping("/contar-servico")
    public Long contarServico() {
        return servicoService.contarServico();
    }

}
