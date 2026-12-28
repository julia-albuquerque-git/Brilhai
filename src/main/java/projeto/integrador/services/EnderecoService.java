package projeto.integrador.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projeto.integrador.models.Endereco;
import projeto.integrador.repositories.EnderecoRepository;

@Service
public class EnderecoService {

    @Autowired
    private EnderecoRepository enderecoRepository;

    public Endereco cadastrarEndereco(Endereco endereco) {
        return enderecoRepository.save(endereco);
    }

    public Endereco atualizarEndereco(Integer id, Endereco endereco) {
        endereco.setId(id);
        return enderecoRepository.save(endereco);
    }

    public Boolean deletarEndereco(Integer id) {
        if (enderecoRepository.existsById(id)) {
            enderecoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Endereco buscarEndereco(Integer id) {
        return enderecoRepository.findById(id).orElse(null);
    }

    public List<Endereco> listarEndereco() {
        return enderecoRepository.findAll();
    }

    public Long contarEndereco() {
        return enderecoRepository.count();
    }

}
