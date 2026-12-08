package com.example.tarefas.services;

import com.example.tarefas.entities.Tarefa;
import com.example.tarefas.repositories.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    public Tarefa criar(Tarefa tarefa) {
        tarefa.setConcluida(false);
        return repository.save(tarefa);
    }

    public List<Tarefa> listar() {
        return repository.findAll();
    }

    public Tarefa buscar(Long id) {
        return repository.findById(id).orElseThrow(() -> new TarefaNaoEncontradaException(id));
    }

    public Tarefa concluir(Long id) {
        Tarefa tarefa = buscar(id);
        tarefa.setConcluida(true);
        return repository.save(tarefa);
    }

    public void remover(Long id) {
        repository.delete(buscar(id));
    }
}
