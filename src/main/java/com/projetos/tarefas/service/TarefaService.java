package com.projetos.tarefas.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.projetos.tarefas.model.TarefaModel;

@Service
public class TarefaService {

    private final List<TarefaModel> tarefaList = new ArrayList<>();
    private Long nextId = 1L;

    public TarefaModel salvarTarefa(TarefaModel tarefa){
        tarefa.setId(nextId);
        tarefaList.add(tarefa);
        nextId++;
        return tarefa;


    }

    public TarefaModel buscarTarefaPorId(Long id) {
        return tarefaList.stream()
            .filter(t -> t.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    public List<TarefaModel> listarTodasAsTarefas() {

        return tarefaList;

    }

    public boolean concluirTarefaPorId(Long id) {
        TarefaModel tarefa = buscarTarefaPorId(id);
        if (tarefa != null) {
            tarefa.setCompleta(true);
            return true; // Operação bem-sucedida
        }
        return false; // Tarefa não encontrada
    }
    

    public TarefaModel atualizarTarefa(Long id, TarefaModel tarefaAtualizada) {
        TarefaModel tarefaExistente = buscarTarefaPorId(id);
        if (tarefaExistente != null) {
            tarefaExistente.setTitulo(tarefaAtualizada.getTitulo());
            tarefaExistente.setDescricao(tarefaAtualizada.getDescricao());
            tarefaExistente.setCompleta(tarefaAtualizada.getCompleta());
            return tarefaExistente;
        }
        //tratamento futuro para impetir atualizacao com valores nulls.
        return null;
    }

    public boolean deletarTarefa(Long id){
        TarefaModel tarefa = buscarTarefaPorId(id);
        if (tarefa != null) {
            return tarefaList.remove(tarefa);

        }
        return false;
    }



}
