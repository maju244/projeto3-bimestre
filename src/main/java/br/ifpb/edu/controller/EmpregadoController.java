package br.ifpb.edu.controller;

import br.ifpb.edu.entity.Empregado;
import br.ifpb.edu.service.EmpregadoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/empregados")
public class EmpregadoController {
    private final EmpregadoService service;

    public EmpregadoController(EmpregadoService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("empregados", service.listarTodos());
        return "listar";
    }

    @GetMapping("/novo")
    public String novoForm(Model model) {
        model.addAttribute("empregado", new Empregado());
        return "cadastrar";
    }

    @PostMapping
    public String salvar(@ModelAttribute Empregado empregado) {
        service.salvar(empregado);
        return "redirect:/empregados";
    }

    @GetMapping("/editar/{id}")
    public String editarForm(@PathVariable Long id, Model model) {
        model.addAttribute("empregado", service.buscarPorId(id));
        return "editar";
    }

    @PostMapping("/editar/{id}")
    public String editar(@PathVariable Long id, @ModelAttribute Empregado empregado) {
        empregado.setId(id);
        service.salvar(empregado);
        return "redirect:/empregados";
    }

    @GetMapping("/remover/{id}")
    public String remover(@PathVariable Long id) {
        service.remover(id);
        return "redirect:/empregados";
    }
}
