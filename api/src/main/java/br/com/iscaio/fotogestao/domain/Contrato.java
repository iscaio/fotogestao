package br.com.iscaio.fotogestao.domain;

import static jakarta.persistence.GenerationType.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import br.com.iscaio.fotogestao.domain.enums.FormaPagamento;
import br.com.iscaio.fotogestao.domain.enums.StatusContrato;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@EqualsAndHashCode(of = "id")
@ToString(of = "id")
public class Contrato {

    @Id
    @GeneratedValue(strategy = IDENTITY)
    private Long id;

    private UUID linkdToken;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pacote_id")
    private Pacote pacote;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    private BigDecimal valor;
    private BigDecimal sinal = BigDecimal.ZERO;
    private Integer parcelas;

    @Enumerated(EnumType.STRING)
    private FormaPagamento formaPagamento;

    private String totalFotosAlbum;
    private LocalDateTime criadoEm;
    private LocalDateTime assinadoEm;

    @Column(columnDefinition = "TEXT")
    private String assinatura;

    @ManyToMany
    @JoinTable(name = "contrato_item", joinColumns = @JoinColumn(name = "contrato_id"), inverseJoinColumns = @JoinColumn(name = "item_id"))
    private Set<Item> itens = new HashSet<>();

    @OneToOne(mappedBy = "contrato", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Evento evento;

    public boolean isAssinado() {
        return assinadoEm != null;
    }

    public StatusContrato getStatus() {
        return isAssinado() ? StatusContrato.ASSINADO : StatusContrato.PENDENTE;
    }

    public String getCodigo() {
        return String.format("CONT-%d-%03d", criadoEm.getYear(), id);
    }

    public void definirEvento(Evento evento) {
        this.evento = evento;
        evento.setContrato(this);
    }
}
