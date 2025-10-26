package br.ifpb.edu.controller;

import br.ifpb.edu.entity.Aluno;
import br.ifpb.edu.entity.DadosPessoais;
import br.ifpb.edu.repository.AlunoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/aluno")
public class AlunoController {

    private final AlunoRepository alunoRepository;

    public AlunoController(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    @GetMapping("/list")
    public String list(Model model) {
        List<Aluno> alunos = alunoRepository.findAll();
        model.addAttribute("alunos", alunos);
        return "aluno/listar";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        Aluno a = new Aluno();
        a.setDados(new DadosPessoais());
        model.addAttribute("aluno", a);
        return "aluno/cadastrar";
    }

    @PostMapping("/save")
    public String save(Aluno aluno) {
        alunoRepository.save(aluno);
        return "redirect:/aluno/list";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Aluno a = alunoRepository.findById(id).orElse(new Aluno());
        if (a.getDados() == null) a.setDados(new DadosPessoais());
        model.addAttribute("aluno", a);
        return "aluno/editar";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        alunoRepository.deleteById(id);
        return "redirect:/aluno/list";
    }
}
