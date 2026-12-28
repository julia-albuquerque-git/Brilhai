package projeto.integrador.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projeto.integrador.models.Conversa;
import projeto.integrador.repositories.ConversaRepository;

@Service
public class ConversaService {

    @Autowired
    private ConversaRepository conversaRepository;

    public Conversa cadastrarConversa(Conversa conversa) {
        return conversaRepository.save(conversa);
    }

    public Conversa atualizarConversa(Integer id, Conversa conversa) {
        conversa.setId(id);
        return conversaRepository.save(conversa);
    }

    public Boolean deletarConversa(Integer id) {
        if (conversaRepository.existsById(id)) {
            conversaRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Conversa buscarConversa(Integer id) {
        return conversaRepository.findById(id).orElse(null);
    }

    public List<Conversa> listarConversa() {
        return conversaRepository.findAll();
    }

    public Long contarConversa() {
        return conversaRepository.count();
    }

}
