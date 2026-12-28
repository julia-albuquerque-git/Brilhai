package projeto.integrador.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projeto.integrador.models.Empresa;
import projeto.integrador.repositories.EmpresaRepository;

@Service
public class EmpresaService {

    @Autowired
    private EmpresaRepository empresaRepository;

    public Empresa cadastrarEmpresa(Empresa empresa) {
        return empresaRepository.save(empresa);
    }

    public Empresa atualizarEmpresa(Integer id, Empresa empresa) {
        empresa.setId(id);
        return empresaRepository.save(empresa);
    }

    public Boolean deletarEmpresa(Integer id) {
        if (empresaRepository.existsById(id)) {
            empresaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Empresa buscarEmpresa(Integer id) {
        return empresaRepository.findById(id).orElse(null);
    }

    public List<Empresa> listarEmpresa() {
        return empresaRepository.findAll();
    }

    public Long contarEmpresa() {
        return empresaRepository.count();
    }

}