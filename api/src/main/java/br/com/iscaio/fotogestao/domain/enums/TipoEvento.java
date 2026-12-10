package br.com.iscaio.fotogestao.domain.enums;

public enum TipoEvento {
    CASAMENTO,
    CASAMENTO_CIVIL,
    PRE_WEDDING,
    ENSAIO;

    public boolean temCerimonia() {
        return this == CASAMENTO || this == CASAMENTO_CIVIL;
    }
}
