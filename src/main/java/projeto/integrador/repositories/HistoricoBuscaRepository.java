package projeto.integrador.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projeto.integrador.models.HistoricoBusca;

public interface HistoricoBuscaRepository extends JpaRepository<HistoricoBusca, Integer> {

}