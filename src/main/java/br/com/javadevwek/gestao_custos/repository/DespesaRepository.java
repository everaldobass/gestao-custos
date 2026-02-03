package br.com.javadevwek.gestao_custos.repository;

import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import br.com.javadevwek.gestao_custos.model.entity.Despesa;

public interface DespesaRepository extends JpaRepository<Despesa, UUID> {


}
