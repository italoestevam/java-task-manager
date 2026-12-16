package br.com.italo.taskmanager.service;
import br.com.italo.taskmanager.model.Tarefa;
import br.com.italo.taskmanager.repository.TarefaRepository;

public class TarefaService {

    private TarefaRepository tarefaRepository = new TarefaRepository();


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
