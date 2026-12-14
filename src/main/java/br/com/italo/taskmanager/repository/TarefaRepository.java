package br.com.italo.taskmanager.repository;
import br.com.italo.taskmanager.model.Tarefa;
import java.util.ArrayList;

public class TarefaRepository {

     private ArrayList<Tarefa> tarefa = new ArrayList<>();

  public void salvar(Tarefa tarefa){
      this.tarefa.add(tarefa);
  };














    public ArrayList<Tarefa> getTarefa() {
        return tarefa;
    }
    public void setTarefa(ArrayList<Tarefa> tarefa) {}

}
