package com.lucasduartepontelo.tarefas.controller;

@Controller
@RequestMapping("/tarefas")
public class TarefaController {
    private final TarefaService service;

    public TarefaController(TarefaService service) { this.service = service; }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("tarefas", service.listar());
        return "lista";
    }

    @PostMapping
    public String salvar(@Valid @ModelAttribute Tarefa tarefa) {
        service.salvar(tarefas);
        return "redirect:/tarefas";
    }
}
