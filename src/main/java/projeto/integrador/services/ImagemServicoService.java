package projeto.integrador.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projeto.integrador.models.ImagemServico;
import projeto.integrador.repositories.ImagemServicoRepository;

@Service
public class ImagemServicoService {

    @Autowired
    private ImagemServicoRepository imagemServicoRepository;

    public ImagemServico cadastrarImagemServico(ImagemServico imagemServico) {
        return imagemServicoRepository.save(imagemServico);
    }

    public ImagemServico atualizarImagemServico(Integer id, ImagemServico imagemServico) {
        imagemServico.setId(id);
        return imagemServicoRepository.save(imagemServico);
    }

    public Boolean deletarImagemServico(Integer id) {
        if (imagemServicoRepository.existsById(id)) {
            imagemServicoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public ImagemServico buscarImagemServico(Integer id) {
        return imagemServicoRepository.findById(id).orElse(null);
    }

    public List<ImagemServico> listarImagemServico() {
        return imagemServicoRepository.findAll();
    }

    public Long contarImagemServico() {
        return imagemServicoRepository.count();
    }

}
