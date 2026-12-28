package projeto.integrador.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import projeto.integrador.models.Empresa;

public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {

}
