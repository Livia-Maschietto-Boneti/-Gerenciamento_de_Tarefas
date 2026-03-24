package atividade.dudaeliv.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import atividade.dudaeliv.Model.TarefaModel;
import atividade.dudaeliv.Repository.TarefaRepository;

import java.util.List;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository repository;

    public TarefaModel criar(TarefaModel tarefa){
        return repository.save(tarefa);
    }

    public List<TarefaModel> listar(){
        return repository.findAll();
    }

    public TarefaModel buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }
}