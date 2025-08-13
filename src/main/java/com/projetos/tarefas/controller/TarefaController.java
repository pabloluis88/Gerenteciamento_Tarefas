package com.projetos.tarefas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetos.tarefas.model.TarefaModel;
import com.projetos.tarefas.service.TarefaService;



@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    public ResponseEntity<TarefaModel> criarTarefa(@RequestBody TarefaModel tarefa) {
        TarefaModel novaTarefa = tarefaService.salvarTarefa(tarefa);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaTarefa);
    }


    @GetMapping
    public ResponseEntity<List<TarefaModel>> listarTodasTarefas() {
        List<TarefaModel> tarefas = tarefaService.listarTodasAsTarefas();
        return ResponseEntity.ok(tarefas);
    }

    // Método para buscar uma única tarefa por ID
    @GetMapping("/{id}")
    public ResponseEntity<TarefaModel> buscarTarefaPorId(@PathVariable Long id) {
        TarefaModel tarefa = tarefaService.buscarTarefaPorId(id);

        if (tarefa != null) {
            return ResponseEntity.ok(tarefa);
        } else {
            return ResponseEntity.notFound().build(); // Retorna 404 Not Found
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<TarefaModel> atualizarTarefa(@PathVariable Long id, @RequestBody TarefaModel tarefaAtualizada) {
        TarefaModel tarefa = tarefaService.atualizarTarefa(id, tarefaAtualizada);
        
        if (tarefa != null) {
            return ResponseEntity.ok(tarefa); // Retorna 200 OK com a tarefa atualizada
        }
        
        return ResponseEntity.notFound().build(); // Retorna 404 Not Found
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTarefa(@PathVariable Long id) {
        boolean deletado = tarefaService.deletarTarefa(id);
        
        if (deletado) {
            return ResponseEntity.noContent().build(); // Retorna 204 No Content
        }
        
        return ResponseEntity.notFound().build(); // Retorna 404 Not Found
    }



}
