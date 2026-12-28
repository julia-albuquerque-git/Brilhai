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

import projeto.integrador.models.Conversa;
import projeto.integrador.services.ConversaService;

@RestController
@RequestMapping("/conversa")
public class ConversaController {

    @Autowired
    private ConversaService conversaService;

    @PostMapping("/cadastrar-conversa")
    public Conversa cadastrarConversa(@RequestBody Conversa conversa) {
        return conversaService.cadastrarConversa(conversa);
    }

    @PutMapping("/atualizar-conversa/{id}")
    public Conversa atualizarConversa(@PathVariable Integer id,
            @RequestBody Conversa conversa) {
        return conversaService.atualizarConversa(id, conversa);
    }

    @DeleteMapping("/deletar-conversa/{id}")
    public Boolean deletarConversa(@PathVariable Integer id) {
        return conversaService.deletarConversa(id);
    }

    @GetMapping("/buscar-conversa/{id}")
    public Conversa buscarConversa(@PathVariable Integer id) {
        return conversaService.buscarConversa(id);
    }

    @GetMapping("/listar-conversa")
    public List<Conversa> listarConversa() {
        return conversaService.listarConversa();
    }

    @GetMapping("/contar-conversa")
    public Long contarConversa() {
        return conversaService.contarConversa();
    }

}
