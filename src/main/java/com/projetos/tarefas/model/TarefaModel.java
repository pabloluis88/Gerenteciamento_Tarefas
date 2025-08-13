package com.projetos.tarefas.model;

import lombok.Data;

@Data
public class TarefaModel {

    private Long id;
    private String titulo;
    private String descricao;
    private Boolean completa; 

}
