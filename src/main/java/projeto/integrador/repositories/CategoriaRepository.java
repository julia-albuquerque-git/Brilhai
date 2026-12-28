package projeto.integrador.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projeto.integrador.models.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

}
