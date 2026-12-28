package projeto.integrador.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projeto.integrador.models.Servico;

public interface ServicoRepository extends JpaRepository<Servico, Integer> {

}
