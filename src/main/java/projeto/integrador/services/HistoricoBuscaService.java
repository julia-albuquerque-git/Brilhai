package projeto.integrador.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projeto.integrador.models.HistoricoBusca;
import projeto.integrador.repositories.HistoricoBuscaRepository;

@Service
public class HistoricoBuscaService {

    @Autowired
    private HistoricoBuscaRepository historicoBuscaRepository;

    public HistoricoBusca cadastrarHistoricoBusca(HistoricoBusca historicoBusca) {
        return historicoBuscaRepository.save(historicoBusca);
    }

    public HistoricoBusca atualizarHistoricoBusca(Integer id, HistoricoBusca historicoBusca) {
        historicoBusca.setId(id);
        return historicoBuscaRepository.save(historicoBusca);
    }

    public Boolean deletarHistoricoBusca(Integer id) {
        if (historicoBuscaRepository.existsById(id)) {
            historicoBuscaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public HistoricoBusca buscarHistoricoBusca(Integer id) {
        return historicoBuscaRepository.findById(id).orElse(null);
    }

    public List<HistoricoBusca> listarHistoricoBusca() {
        return historicoBuscaRepository.findAll();
    }

    public Long contarHistoricoBusca() {
        return historicoBuscaRepository.count();
    }

}
