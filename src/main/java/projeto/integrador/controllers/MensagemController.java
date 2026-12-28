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

import projeto.integrador.models.Mensagem;
import projeto.integrador.services.MensagemService;

@RestController
@RequestMapping("/mensagem")
public class MensagemController {

    @Autowired
    private MensagemService mensagemService;

    @PostMapping("/cadastrar-mensagem")
    public Mensagem cadastrarMensagem(@RequestBody Mensagem mensagem) {
        return mensagemService.cadastrarMensagem(mensagem);
    }

    @PutMapping("/atualizar-mensagem/{id}")
    public Mensagem atualizarMensagem(@PathVariable Integer id,
            @RequestBody Mensagem mensagem) {
        return mensagemService.atualizarMensagem(id, mensagem);
    }

    @DeleteMapping("/deletar-mensagem/{id}")
    public Boolean deletarMensagem(@PathVariable Integer id) {
        return mensagemService.deletarMensagem(id);
    }

    @GetMapping("/buscar-mensagem/{id}")
    public Mensagem buscarMensagem(@PathVariable Integer id) {
        return mensagemService.buscarMensagem(id);
    }

    @GetMapping("/listar-mensagem")
    public List<Mensagem> listarMensagem() {
        return mensagemService.listarMensagem();
    }

    @GetMapping("/contar-mensagem")
    public Long contarMensagem() {
        return mensagemService.contarMensagem();
    }

}
