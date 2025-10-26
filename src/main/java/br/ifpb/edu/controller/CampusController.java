package br.ifpb.edu.controller;

import br.ifpb.edu.entity.Campus;
import br.ifpb.edu.repository.CampusRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/campus")
public class CampusController {

    private final CampusRepository campusRepository;

    public CampusController(CampusRepository campusRepository) {
        this.campusRepository = campusRepository;
    }

    @GetMapping("/list")
    public String list(Model model) {
        List<Campus> items = campusRepository.findAll();
        model.addAttribute("campi", items);
        return "campus/listar";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("campus", new Campus());
        return "campus/cadastrar";
    }

    @PostMapping("/save")
    public String save(Campus campus) {
        campusRepository.save(campus);
        return "redirect:/campus/list";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Campus c = campusRepository.findById(id).orElse(new Campus());
        model.addAttribute("campus", c);
        return "campus/editar";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        campusRepository.deleteById(id);
        return "redirect:/campus/list";
    }
}
