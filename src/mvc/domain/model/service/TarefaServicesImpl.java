package mvc.domain.model.service;

import java.util.List;

import mvc.domain.model.dto.tarefa.Tarefa;
import mvc.domain.model.repository.TarefaRepository;

public class TarefaServicesImpl {

	private List<Tarefa> tarefas;

	private TarefaRepository repository;

	public TarefaServicesImpl() {

        repository = new TarefaRepository();

        tarefas = repository.carregar();
    }

	public boolean adicionarTarefa(Tarefa tarefa) {

		if (tarefa.getTitulo().isBlank()) {

			return false;
		}

		tarefas.add(tarefa);

		repository.salvar(tarefas);

		return true;
	}

	public List<Tarefa> listarTarefas() {

		return tarefas;
	}

	public boolean concluirTarefa(int indice) {

		if (indice < 0 || indice >= tarefas.size()) {

			return false;
		}

		tarefas.get(indice).setConcluida(true);

		repository.salvar(tarefas);

		return true;
	}

	public boolean removerTarefa(int indice) {

		if (indice < 0 || indice >= tarefas.size()) {

			return false;
		}

		tarefas.remove(indice);

		repository.salvar(tarefas);

		return true;
	}
}
