package atividade.dudaeliv.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import atividade.dudaeliv.Model.TarefaModel;
import atividade.dudaeliv.Service.TarefaService;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    public TarefaModel criar(@RequestBody TarefaModel tarefa){
        return tarefaService.criar(tarefa);
    }

    @GetMapping
    public List<TarefaModel> listar(){
        return tarefaService.listar();
    }

    @GetMapping("/{id}")
    public TarefaModel buscar(@PathVariable Long id){
        return tarefaService.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        tarefaService.deletar(id);
    }
}