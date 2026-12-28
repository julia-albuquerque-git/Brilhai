package projeto.integrador.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projeto.integrador.models.Disponibilidade;
import projeto.integrador.repositories.DisponibilidadeRepository;

@Service
public class DisponibilidadeService {

    @Autowired
    private DisponibilidadeRepository disponibilidadeRepository;

    public Disponibilidade cadastrarDisponibilidade(Disponibilidade disponibilidade) {
        return disponibilidadeRepository.save(disponibilidade);
    }

    public Disponibilidade atualizarDisponibilidade(Integer id, Disponibilidade disponibilidade) {
        disponibilidade.setId(id);
        return disponibilidadeRepository.save(disponibilidade);
    }

    public Boolean deletarDisponibilidade(Integer id) {
        if (disponibilidadeRepository.existsById(id)) {
            disponibilidadeRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Disponibilidade buscarDisponibilidade(Integer id) {
        return disponibilidadeRepository.findById(id).orElse(null);
    }

    public List<Disponibilidade> listarDisponibilidade() {
        return disponibilidadeRepository.findAll();
    }

    public Long contarDisponibilidade() {
        return disponibilidadeRepository.count();
    }

}