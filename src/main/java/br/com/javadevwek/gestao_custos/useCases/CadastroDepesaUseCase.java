package br.com.javadevwek.gestao_custos.useCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import br.com.javadevwek.gestao_custos.model.entity.Despesa;
import br.com.javadevwek.gestao_custos.repository.DespesaRepository;

@Service
public class CadastroDepesaUseCase {

    @Autowired
    private DespesaRepository despesaRepository;

    public Despesa execute(Despesa despesa){

        despesa = despesaRepository.save(despesa);

        if(despesa.getCategoria() == null || despesa.getDescricao() == null || despesa.getData() == null
         || despesa.getData_criacao() == null || despesa.getEmail() == null || despesa.getValor() == null){
             
            throw new IllegalArgumentException("Preencher todos os campos!");
         }

        System.out.println(despesa);
        return despesa;
    }

}
