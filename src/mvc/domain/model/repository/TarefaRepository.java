package mvc.domain.model.repository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import mvc.domain.model.dto.tarefa.Tarefa;

public class TarefaRepository {

    private final String ARQUIVO = "tarefas.csv";

    public void salvar(List<Tarefa> tarefas) {

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter(ARQUIVO))) {

            for (Tarefa t : tarefas) {

                bw.write(
                        t.getTitulo() + ";" +
                        t.getDescricao() + ";" +
                        t.getDataVencimento() + ";" +
                        t.isConcluida()
                );

                bw.newLine();
            }

        } catch (IOException e) {

            System.out.println("Erro ao salvar.");
        }
    }

    public List<Tarefa> carregar() {

        List<Tarefa> lista = new ArrayList<>();

        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) {
            return lista;
        }

        try (BufferedReader br =
                     new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(";");

                Tarefa tarefa = new Tarefa(
                        dados[0],
                        dados[1],
                        LocalDate.parse(dados[2])
                );

                tarefa.setConcluida(
                        Boolean.parseBoolean(dados[3])
                );

                lista.add(tarefa);
            }

        } catch (IOException e) {

            System.out.println("Erro ao carregar.");
        }

        return lista;
    }
}