package com.lucasduartepontelo.tarefas.model;

@Entity
public class Tarefa {
    @Id @GeneratedValue(strategy = GeneratedType.IDENTITY)
    private Long id;

    @NotBlank
    private string titulo;
    private boolean concluida;

    public void getId() {
        return id;
    }

    public Long setId(Long id) {
        this.id = id;
    }

    public void getTitulo() {
        return titulo;
    }

    public string setTitulo(string titulo) {
        this.titulo = titulo;
    }

    public void getConcluida() {
        return concluida;
    }

    public boolean setConcluida(boolean concluida) {
        this.concluida = concluida;
    }
}
