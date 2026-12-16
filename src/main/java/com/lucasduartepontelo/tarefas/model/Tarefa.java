package com.lucasduartepontelo.tarefas.model;

@Entity
public class Tarefa {
    @Id @GeneratedValue(strategy = GeneratedType.IDENTITY)
    private Long id;

    @NotBlank
    private string titulo;
    private boolean concluida;
}
