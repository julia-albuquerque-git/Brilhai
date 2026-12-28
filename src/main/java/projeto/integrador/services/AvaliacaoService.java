package projeto.integrador.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projeto.integrador.models.Avaliacao;
import projeto.integrador.repositories.AvaliacaoRepository;

@Service
public class AvaliacaoService {

    @Autowired
    private AvaliacaoRepository avaliacaoRepository;

    public Avaliacao cadastrarAvaliacao(Avaliacao avaliacao) {
        return avaliacaoRepository.save(avaliacao);
    }

    public Avaliacao atualizarAvaliacao(Integer id, Avaliacao avaliacao) {
        avaliacao.setId(id);
        return avaliacaoRepository.save(avaliacao);
    }

    public Boolean deletarAvaliacao(Integer id) {
        if (avaliacaoRepository.existsById(id)) {
            avaliacaoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Avaliacao buscarAvaliacao(Integer id) {
        return avaliacaoRepository.findById(id).orElse(null);
    }

    public List<Avaliacao> listarAvaliacao() {
        return avaliacaoRepository.findAll();
    }

    public Long contarAvaliacao() {
        return avaliacaoRepository.count();
    }

}
