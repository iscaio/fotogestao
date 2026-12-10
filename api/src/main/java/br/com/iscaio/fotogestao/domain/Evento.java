package br.com.iscaio.fotogestao.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;

import static jakarta.persistence.GenerationType.IDENTITY;

@Entity
@Getter
@Setter
@EqualsAndHashCode(of = "id")
@ToString(of = "id")
public class Evento {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "contrato_id")
    private Contrato contrato;

    private String nomeParceiro;
    private LocalDate dataEvento;
    private LocalTime horaEvento;
    private String cidade;
    private String localCerimonia;
    private String localRecepcao;
    private String localMakingOf;
    private String cerimonial;
}