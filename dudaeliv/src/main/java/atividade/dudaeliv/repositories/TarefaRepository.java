package atividade.dudaeliv.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import atividade.dudaeliv.Model.TarefaModel;

public interface TarefaRepository extends JpaRepository<TarefaModel, Long> {

}