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

import projeto.integrador.models.Endereco;
import projeto.integrador.services.EnderecoService;

@RestController
@RequestMapping("/endereco")
public class EnderecoController {

    @Autowired
    private EnderecoService enderecoService;

    @PostMapping("/cadastrar-endereco")
    public Endereco cadastrarEndereco(@RequestBody Endereco endereco) {
        return enderecoService.cadastrarEndereco(endereco);
    }

    @PutMapping("/atualizar-endereco/{id}")
    public Endereco atualizarEndereco(@PathVariable Integer id,
            @RequestBody Endereco endereco) {
        return enderecoService.atualizarEndereco(id, endereco);
    }

    @DeleteMapping("/deletar-endereco/{id}")
    public Boolean deletarEndereco(@PathVariable Integer id) {
        return enderecoService.deletarEndereco(id);
    }

    @GetMapping("/buscar-endereco/{id}")
    public Endereco buscarEndereco(@PathVariable Integer id) {
        return enderecoService.buscarEndereco(id);
    }

    @GetMapping("/listar-endereco")
    public List<Endereco> listarEndereco() {
        return enderecoService.listarEndereco();
    }

    @GetMapping("/contar-endereco")
    public Long contarEndereco() {
        return enderecoService.contarEndereco();
    }

}
