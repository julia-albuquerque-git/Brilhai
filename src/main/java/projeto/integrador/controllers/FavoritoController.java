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

import projeto.integrador.models.Favorito;
import projeto.integrador.services.FavoritoService;

@RestController
@RequestMapping("/favorito")
public class FavoritoController {

    @Autowired
    private FavoritoService favoritoService;

    @PostMapping("/cadastrar-favorito")
    public Favorito cadastrarFavorito(@RequestBody Favorito favorito) {
        return favoritoService.cadastrarFavorito(favorito);
    }

    @PutMapping("/atualizar-favorito/{id}")
    public Favorito atualizarFavorito(@PathVariable Integer id,
            @RequestBody Favorito favorito) {
        return favoritoService.atualizarFavorito(id, favorito);
    }

    @DeleteMapping("/deletar-favorito/{id}")
    public Boolean deletarFavorito(@PathVariable Integer id) {
        return favoritoService.deletarFavorito(id);
    }

    @GetMapping("/buscar-favorito/{id}")
    public Favorito buscarFavorito(@PathVariable Integer id) {
        return favoritoService.buscarFavorito(id);
    }

    @GetMapping("/listar-favorito")
    public List<Favorito> listarFavorito() {
        return favoritoService.listarFavorito();
    }

    @GetMapping("/contar-favorito")
    public Long contarFavorito() {
        return favoritoService.contarFavorito();
    }

}