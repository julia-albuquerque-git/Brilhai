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

import projeto.integrador.models.ImagemServico;
import projeto.integrador.services.ImagemServicoService;

@RestController
@RequestMapping("/imagemservico")
public class ImagemServicoController {

    @Autowired
    private ImagemServicoService imagemServicoService;

    @PostMapping("/cadastrar-imagemservico")
    public ImagemServico cadastrarImagemServico(@RequestBody ImagemServico imagemServico) {
        return imagemServicoService.cadastrarImagemServico(imagemServico);
    }

    @PutMapping("/atualizar-imagemservico/{id}")
    public ImagemServico atualizarImagemServico(@PathVariable Integer id,
            @RequestBody ImagemServico imagemServico) {
        return imagemServicoService.atualizarImagemServico(id, imagemServico);
    }

    @DeleteMapping("/deletar-imagemservico/{id}")
    public Boolean deletarImagemServico(@PathVariable Integer id) {
        return imagemServicoService.deletarImagemServico(id);
    }

    @GetMapping("/buscar-imagemservico/{id}")
    public ImagemServico buscarImagemServico(@PathVariable Integer id) {
        return imagemServicoService.buscarImagemServico(id);
    }

    @GetMapping("/listar-imagemservico")
    public List<ImagemServico> listarImagemServico() {
        return imagemServicoService.listarImagemServico();
    }

    @GetMapping("/contar-imagemservico")
    public Long contarImagemServico() {
        return imagemServicoService.contarImagemServico();
    }

}
