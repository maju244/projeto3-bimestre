package br.ifpb.edu.repository;

import java.util.List;

import br.ifpb.edu.entity.Curso;

public interface CursoRepository {

	List<Curso> findAll();

	void save(Curso curso);

	Object findById(Long id);

	void deleteById(Long id);

}
