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

import projeto.integrador.models.Categoria;
import projeto.integrador.services.CategoriaService;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping("/cadastrar-categoria")
    public Categoria cadastrarCategoria(@RequestBody Categoria categoria) {
        return categoriaService.cadastrarCategoria(categoria);
    }

    @PutMapping("/atualizar-categoria/{id}")
    public Categoria atualizarCategoria(@PathVariable Integer id,
            @RequestBody Categoria categoria) {
        return categoriaService.atualizarCategoria(id, categoria);
    }

    @DeleteMapping("/deletar-categoria/{id}")
    public Boolean deletarCategoria(@PathVariable Integer id) {
        return categoriaService.deletarCategoria(id);
    }

    @GetMapping("/buscar-categoria/{id}")
    public Categoria buscarCategoria(@PathVariable Integer id) {
        return categoriaService.buscarCategoria(id);
    }

    @GetMapping("/listar-categoria")
    public List<Categoria> listarCategoria() {
        return categoriaService.listarCategoria();
    }

    @GetMapping("/contar-categoria")
    public Long contarCategoria() {
        return categoriaService.contarCategoria();
    }

}
