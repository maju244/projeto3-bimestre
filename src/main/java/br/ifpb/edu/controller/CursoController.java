package br.ifpb.edu.controller;

import br.ifpb.edu.entity.Curso;
import br.ifpb.edu.repository.CampusRepository;
import br.ifpb.edu.repository.CursoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/curso")
public class CursoController {

    private final CursoRepository cursoRepository;
    private final CampusRepository campusRepository;

    public CursoController(CursoRepository cursoRepository, CampusRepository campusRepository) {
        this.cursoRepository = cursoRepository;
        this.campusRepository = campusRepository;
    }

    @GetMapping("/list")
    public String list(Model model) {
        List<Curso> items = cursoRepository.findAll();
        model.addAttribute("cursos", items);
        return "curso/listar";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("curso", new Curso());
        model.addAttribute("campi", campusRepository.findAll());
        return "curso/cadastrar";
    }

    @PostMapping("/save")
    public String save(Curso curso) {
        cursoRepository.save(curso);
        return "redirect:/curso/list";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Curso c = cursoRepository.findById(id).orElse(new Curso());
        model.addAttribute("curso", c);
        model.addAttribute("campi", campusRepository.findAll());
        return "curso/editar";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        cursoRepository.deleteById(id);
        return "redirect:/curso/list";
    }
}
