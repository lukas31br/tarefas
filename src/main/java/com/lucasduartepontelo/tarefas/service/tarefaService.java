package com.lucasduartepontelo.tarefas.service;

@Service
public class TarefaService {
    private final TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    public List<Tarefa> listar() { return repository.findAll(); }

    public Tarefa salvar(Tarefa t) { return repository.save(t); }

    public void excluir(Long id) { repository.deleteById(id); }
}