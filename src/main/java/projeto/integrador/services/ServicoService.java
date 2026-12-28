package projeto.integrador.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projeto.integrador.models.Servico;
import projeto.integrador.repositories.ServicoRepository;

@Service
public class ServicoService {

    @Autowired
    private ServicoRepository servicoRepository;

    public Servico cadastrarServico(Servico servico) {
        return servicoRepository.save(servico);
    }

    public Servico atualizarServico(Integer id, Servico servico) {
        servico.setId(id);
        return servicoRepository.save(servico);
    }

    public Boolean deletarServico(Integer id) {
        if (servicoRepository.existsById(id)) {
            servicoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Servico buscarServico(Integer id) {
        return servicoRepository.findById(id).orElse(null);
    }

    public List<Servico> listarServico() {
        return servicoRepository.findAll();
    }

    public Long contarServico() {
        return servicoRepository.count();
    }

}
