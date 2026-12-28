package projeto.integrador.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projeto.integrador.models.Conversa;

public interface ConversaRepository extends JpaRepository<Conversa, Integer> {

}
