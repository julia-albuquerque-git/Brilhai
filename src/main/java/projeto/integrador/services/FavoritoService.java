package projeto.integrador.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import projeto.integrador.models.Favorito;
import projeto.integrador.repositories.FavoritoRepository;

@Service
public class FavoritoService {

    @Autowired
    private FavoritoRepository favoritoRepository;

    public Favorito cadastrarFavorito(Favorito favorito) {
        return favoritoRepository.save(favorito);
    }

    public Favorito atualizarFavorito(Integer id, Favorito favorito) {
        favorito.setId(id);
        return favoritoRepository.save(favorito);
    }

    public Boolean deletarFavorito(Integer id) {
        if (favoritoRepository.existsById(id)) {
            favoritoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public Favorito buscarFavorito(Integer id) {
        return favoritoRepository.findById(id).orElse(null);
    }

    public List<Favorito> listarFavorito() {
        return favoritoRepository.findAll();
    }

    public Long contarFavorito() {
        return favoritoRepository.count();
    }

}
