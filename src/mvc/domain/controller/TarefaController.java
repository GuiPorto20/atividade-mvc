package mvc.domain.controller;

import java.time.LocalDate;
import java.util.List;

import mvc.domain.model.dto.tarefa.Tarefa;
import mvc.domain.model.service.TarefaServicesImpl;

public class TarefaController {

    private TarefaServicesImpl service;

    public TarefaController() {

        service = new TarefaServicesImpl();
    }

    public boolean cadastrarTarefa(
            String titulo,
            String descricao,
            LocalDate data
    ) {

        Tarefa tarefa =
                new Tarefa(titulo, descricao, data);

        return service.adicionarTarefa(tarefa);
    }

    public List<Tarefa> listarTarefas() {

        return service.listarTarefas();
    }

    public boolean concluirTarefa(int indice) {

        return service.concluirTarefa(indice);
    }

    public boolean removerTarefa(int indice) {

        return service.removerTarefa(indice);
    }}