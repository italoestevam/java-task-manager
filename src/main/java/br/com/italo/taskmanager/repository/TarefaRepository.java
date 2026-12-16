package br.com.italo.taskmanager.repository;
import br.com.italo.taskmanager.model.Tarefa;
import com.sun.source.tree.BreakTree;

import java.util.ArrayList;
import java.util.Optional;

public class TarefaRepository {

     private ArrayList<Tarefa> tarefa = new ArrayList<>();

    public ArrayList<Tarefa> getTarefa() {
        return tarefa;
    }

  public void salvar(Tarefa tarefa){
      this.tarefa.add(tarefa);
  };


    public ArrayList<Tarefa> listarTarefa(){
        return this.tarefa;
    };

    public Tarefa buscarTarefaPorId(Long id){
        for (Tarefa t : this.tarefa) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    };

    public Optional<Tarefa> buscarPorTitulo(String titulo){
        for (Tarefa t : this.tarefa) {
            if (t.getTitulo().equalsIgnoreCase(titulo)) {
                return Optional.of(t);
                //encontrou a tarefa e devolve o objeto.
            }
        }
        return Optional.empty();
        //percorreu a lista e não encontrou nada.
    }


    public boolean removerTarefa(Long id){
        Tarefa encontrado = this.buscarTarefaPorId(id);
        if (encontrado != null) {
            this.tarefa.remove(encontrado);
            return true;
        }
        return false;


    };





    public void setTarefa(ArrayList<Tarefa> tarefa) {}

}
