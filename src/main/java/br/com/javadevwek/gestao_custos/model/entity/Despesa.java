package br.com.javadevwek.gestao_custos.model.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "despesa")

@Getter
@Setter

public class Despesa {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    
    @Column(length = 100, nullable = false)
    private String descricao;

    @Column(length = 100, nullable = false)
    private LocalDate data;

    @Column(length = 100, nullable = false)
    private BigDecimal valor;
    
    @Column(length = 100, nullable = false)
    private String categoria;

    @Column(length = 100, nullable = false)
    private String email;

    @CreationTimestamp
    private LocalDate data_criacao;
    

}
