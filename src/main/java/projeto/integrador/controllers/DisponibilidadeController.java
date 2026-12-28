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

import projeto.integrador.models.Disponibilidade;
import projeto.integrador.services.DisponibilidadeService;

@RestController
@RequestMapping("/disponibilidade")
public class DisponibilidadeController {

    @Autowired
    private DisponibilidadeService disponibilidadeService;

    @PostMapping("/cadastrar-disponibilidade")
    public Disponibilidade cadastrarDisponibilidade(@RequestBody Disponibilidade disponibilidade) {
        return disponibilidadeService.cadastrarDisponibilidade(disponibilidade);
    }

    @PutMapping("/atualizar-disponibilidade/{id}")
    public Disponibilidade atualizarDisponibilidade(@PathVariable Integer id,
            @RequestBody Disponibilidade disponibilidade) {
        return disponibilidadeService.atualizarDisponibilidade(id, disponibilidade);
    }

    @DeleteMapping("/deletar-disponibilidade/{id}")
    public Boolean deletarDisponibilidade(@PathVariable Integer id) {
        return disponibilidadeService.deletarDisponibilidade(id);
    }

    @GetMapping("/buscar-disponibilidade/{id}")
    public Disponibilidade buscarDisponibilidade(@PathVariable Integer id) {
        return disponibilidadeService.buscarDisponibilidade(id);
    }

    @GetMapping("/listar-disponibilidade")
    public List<Disponibilidade> listarDisponibilidade() {
        return disponibilidadeService.listarDisponibilidade();
    }

    @GetMapping("/contar-disponibilidade")
    public Long contarDisponibilidade() {
        return disponibilidadeService.contarDisponibilidade();
    }

}
