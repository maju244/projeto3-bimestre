package br.ifpb.edu.service;

import br.ifpb.edu.entity.Empregado;
import br.ifpb.edu.repository.EmpregadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpregadoService {
    private final EmpregadoRepository repository;

    public EmpregadoService(EmpregadoRepository repository) {
        this.repository = repository;
    }

    public List<Empregado> listarTodos() {
        return repository.findAll();
    }

    public Empregado buscarPorId(Long id) {
        Optional<Empregado> emp = repository.findById(id);
        return emp.orElseThrow(() -> new IllegalArgumentException("Empregado não encontrado: " + id));
    }

    public void salvar(Empregado empregado) {
        repository.save(empregado);
    }

    public void remover(Long id) {
        repository.deleteById(id);
    }
}
