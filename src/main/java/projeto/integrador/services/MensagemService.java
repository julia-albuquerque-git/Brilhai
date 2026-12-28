package projeto.integrador.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projeto.integrador.models.Mensagem;
import projeto.integrador.repositories.MensagemRepository;

@Service
public class MensagemService {

    @Autowired
    private MensagemRepository mensagemRepository;

    public Mensagem cadastrarMensagem(Mensagem mensagem) {
        return mensagemRepository.save(mensagem);
    }

    public Mensagem atualizarMensagem(Integer id, Mensagem mensagem) {
        mensagem.setId(id);
        return mensagemRepository.save(mensagem);
    }

    public Boolean deletarMensagem(Integer id) {
        if (mensagemRepository.existsById(id)) {
            mensagemRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Mensagem buscarMensagem(Integer id) {
        return mensagemRepository.findById(id).orElse(null);
    }

    public List<Mensagem> listarMensagem() {
        return mensagemRepository.findAll();
    }

    public Long contarMensagem() {
        return mensagemRepository.count();
    }

}
