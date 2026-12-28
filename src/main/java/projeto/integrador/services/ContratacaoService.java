package projeto.integrador.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projeto.integrador.models.Contratacao;
import projeto.integrador.repositories.ContratacaoRepository;

@Service
public class ContratacaoService {

    @Autowired
    private ContratacaoRepository contratacaoRepository;

    public Contratacao cadastrarContratacao(Contratacao contratacao) {
        return contratacaoRepository.save(contratacao);
    }

    public Contratacao atualizarContratacao(Integer id, Contratacao contratacao) {
        contratacao.setId(id);
        return contratacaoRepository.save(contratacao);
    }

    public Boolean deletarContratacao(Integer id) {
        if (contratacaoRepository.existsById(id)) {
            contratacaoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Contratacao buscarContratacao(Integer id) {
        return contratacaoRepository.findById(id).orElse(null);
    }

    public List<Contratacao> listarContratacao() {
        return contratacaoRepository.findAll();
    }

    public Long contarContratacao() {
        return contratacaoRepository.count();
    }

}
