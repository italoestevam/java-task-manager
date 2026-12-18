package br.com.italo.taskmanager.service;
import br.com.italo.taskmanager.model.Tarefa;
import br.com.italo.taskmanager.repository.TarefaRepository;

import java.util.Optional;

public class TarefaService {

     private TarefaRepository tarefaRepository = new TarefaRepository();

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }


    public Tarefa cadastrarTarefa(String titulo){


        Optional<Tarefa> encontrada =
                tarefaRepository.buscarPorTitulo(titulo);
        if(encontrada.isPresent()){
            throw new IllegalArgumentException("Tarefa já existente");
        }
        Tarefa novatarefa = new Tarefa();
          novatarefa.setTitulo(titulo);

        tarefaRepository.salvar(novatarefa);
        return novatarefa;
    }



    /*public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    };
    /*public TarefaRepository cadastrarTarefa( Long id, String titulo){

        if(tarefaRepository.isPresent()){
            throw new IllegalArgumentException("Tarefa existente");
        }
        return tarefaRepository.salvar(Tarefa);
    };//


}
