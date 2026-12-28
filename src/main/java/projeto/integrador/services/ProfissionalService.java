package projeto.integrador.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projeto.integrador.models.Profissional;
import projeto.integrador.models.Usuario;
import projeto.integrador.repositories.ProfissionalRepository;
import projeto.integrador.repositories.UsuarioRepository;

@Service
public class ProfissionalService {

    @Autowired
    private ProfissionalRepository profissionalRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;


    public Profissional cadastrarProfissional(Profissional profissional) {

        if (profissional.getUsuario() == null ||
            profissional.getUsuario().getId() == null ||
            profissional.getUsuario().getId() <= 0) {

            throw new RuntimeException(
                "Informe um ID de usuário válido."
            );
        }

        Integer usuarioId = profissional.getUsuario().getId();

        Usuario usuario = usuarioRepository.findById(usuarioId)
            .orElseThrow(() ->
                new RuntimeException(
                    "Usuário não encontrado."
                )
            );

        profissional.setUsuario(usuario);

        return profissionalRepository.save(profissional);
    }


    public Profissional atualizarProfissional(
            Integer id,
            Profissional profissional) {

        profissional.setId(id);

        return profissionalRepository.save(profissional);
    }


    public Boolean deletarProfissional(Integer id) {

        if (profissionalRepository.existsById(id)) {

            profissionalRepository.deleteById(id);

            return true;
        }

        return false;
    }


    public Profissional buscarProfissional(Integer id) {

        return profissionalRepository
                .findById(id)
                .orElse(null);
    }


    public List<Profissional> listarProfissional() {

        return profissionalRepository.findAll();
    }


    public Long contarProfissional() {

        return profissionalRepository.count();
    }
}