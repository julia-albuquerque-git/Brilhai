package projeto.integrador.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projeto.integrador.models.Profissional;

public interface ProfissionalRepository extends JpaRepository<Profissional, Integer> {

}
