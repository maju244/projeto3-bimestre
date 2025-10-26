package br.ifpb.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.ifpb.edu.entity.Empregado;

public interface EmpregadoRepository extends JpaRepository<Empregado, Long> {
}
