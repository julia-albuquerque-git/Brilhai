package projeto.integrador.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projeto.integrador.models.Favorito;

public interface FavoritoRepository extends JpaRepository<Favorito, Integer> {

}