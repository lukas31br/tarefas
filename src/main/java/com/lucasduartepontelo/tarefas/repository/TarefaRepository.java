package com.lucasduartepontelo.tarefas.repository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    List<Tarefa> findByConcluida(boolean concluida);
}
