package projeto.integrador.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projeto.integrador.models.Mensagem;

public interface MensagemRepository extends JpaRepository<Mensagem, Integer> {

}