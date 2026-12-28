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

import projeto.integrador.models.Profissional;
import projeto.integrador.services.ProfissionalService;

@RestController
@RequestMapping("/profissional")
public class ProfissionalController {

    @Autowired
    private ProfissionalService profissionalService;

    @PostMapping("/cadastrar-profissional")
    public Profissional cadastrarProfissional(@RequestBody Profissional profissional) {
        return profissionalService.cadastrarProfissional(profissional);
    }

    @PutMapping("/atualizar-profissional/{id}")
    public Profissional atualizarProfissional(@PathVariable Integer id,
            @RequestBody Profissional profissional) {
        return profissionalService.atualizarProfissional(id, profissional);
    }

    @DeleteMapping("/deletar-profissional/{id}")
    public Boolean deletarProfissional(@PathVariable Integer id) {
        return profissionalService.deletarProfissional(id);
    }

    @GetMapping("/buscar-profissional/{id}")
    public Profissional buscarProfissional(@PathVariable Integer id) {
        return profissionalService.buscarProfissional(id);
    }

    @GetMapping("/listar-profissional")
    public List<Profissional> listarProfissional() {
        return profissionalService.listarProfissional();
    }

    @GetMapping("/contar-profissional")
    public Long contarProfissional() {
        return profissionalService.contarProfissional();
    }

}
