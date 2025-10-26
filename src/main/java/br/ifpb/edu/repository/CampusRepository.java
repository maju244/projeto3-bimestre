package br.ifpb.edu.repository;

import br.ifpb.edu.entity.Campus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CampusRepository extends JpaRepository<Campus, Long> { }
