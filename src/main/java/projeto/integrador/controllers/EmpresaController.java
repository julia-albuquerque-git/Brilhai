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

import projeto.integrador.models.Empresa;
import projeto.integrador.services.EmpresaService;

@RestController
@RequestMapping("/empresa")
public class EmpresaController {

    @Autowired
    private EmpresaService empresaService;

    @PostMapping("/cadastrar-empresa")
    public Empresa cadastrarEmpresa(@RequestBody Empresa empresa) {
        return empresaService.cadastrarEmpresa(empresa);
    }

    @PutMapping("/atualizar-empresa/{id}")
    public Empresa atualizarEmpresa(@PathVariable Integer id,
            @RequestBody Empresa empresa) {
        return empresaService.atualizarEmpresa(id, empresa);
    }

    @DeleteMapping("/deletar-empresa/{id}")
    public Boolean deletarEmpresa(@PathVariable Integer id) {
        return empresaService.deletarEmpresa(id);
    }

    @GetMapping("/buscar-empresa/{id}")
    public Empresa buscarEmpresa(@PathVariable Integer id) {
        return empresaService.buscarEmpresa(id);
    }

    @GetMapping("/listar-empresa")
    public List<Empresa> listarEmpresa() {
        return empresaService.listarEmpresa();
    }

    @GetMapping("/contar-empresa")
    public Long contarEmpresa() {
        return empresaService.contarEmpresa();
    }

}
