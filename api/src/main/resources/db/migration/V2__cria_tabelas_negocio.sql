CREATE TABLE item (
    id    BIGSERIAL   PRIMARY KEY,
    grupo VARCHAR(20) NOT NULL,
    nome  VARCHAR(60) NOT NULL,
    ordem INTEGER     NOT NULL,
    CONSTRAINT ck_item_grupo CHECK (grupo IN ('PRE_CASAMENTO', 'ALBUM', 'ACABAMENTO', 'EXTRAS', 'FOTOS_CASAMENTO')),
    CONSTRAINT uk_item_grupo_nome UNIQUE (grupo, nome)
);

CREATE TABLE pacote (
    id                BIGSERIAL     PRIMARY KEY,
    nome              VARCHAR(80)   NOT NULL,
    descricao         VARCHAR(200),
    tipo_evento       VARCHAR(20)   NOT NULL,
    valor             NUMERIC(10,2) NOT NULL,
    total_fotos_album VARCHAR(60)   NOT NULL,
    ativo             BOOLEAN       NOT NULL DEFAULT TRUE,
    CONSTRAINT ck_pacote_tipo_evento CHECK (tipo_evento IN ('CASAMENTO', 'CASAMENTO_CIVIL', 'PRE_WEDDING', 'ENSAIO')),
    CONSTRAINT ck_pacote_valor CHECK (valor > 0)
);

CREATE TABLE pacote_item (
    pacote_id BIGINT NOT NULL REFERENCES pacote (id),
    item_id   BIGINT NOT NULL REFERENCES item (id),
    PRIMARY KEY (pacote_id, item_id)
);

CREATE TABLE cliente (
    id       BIGSERIAL    PRIMARY KEY,
    nome     VARCHAR(120) NOT NULL,
    cpf      VARCHAR(11)  NOT NULL UNIQUE,
    email    VARCHAR(120) NOT NULL,
    telefone VARCHAR(11)  NOT NULL
);

CREATE TABLE contrato (
    id                BIGSERIAL     PRIMARY KEY,
    link_token        UUID          NOT NULL UNIQUE,
    pacote_id         BIGINT        NOT NULL REFERENCES pacote (id),
    cliente_id        BIGINT        REFERENCES cliente (id),
    valor             NUMERIC(10,2) NOT NULL,
    sinal             NUMERIC(10,2) NOT NULL DEFAULT 0,
    parcelas          INTEGER       NOT NULL,
    forma_pagamento   VARCHAR(20)   NOT NULL,
    total_fotos_album VARCHAR(60)   NOT NULL,
    criado_em         TIMESTAMP     NOT NULL DEFAULT now(),
    assinado_em       TIMESTAMP,
    assinatura        TEXT,
    CONSTRAINT ck_contrato_valor CHECK (valor > 0),
    CONSTRAINT ck_contrato_sinal CHECK (sinal >= 0 AND sinal <= valor),
    CONSTRAINT ck_contrato_parcelas CHECK (parcelas BETWEEN 1 AND 6),
    CONSTRAINT ck_contrato_forma_pagamento CHECK (forma_pagamento IN ('PIX', 'CARTAO', 'BOLETO', 'PRE_DATADO')),
    CONSTRAINT ck_contrato_assinatura CHECK ((assinado_em IS NULL) = (assinatura IS NULL))
);

CREATE TABLE contrato_item (
    contrato_id BIGINT NOT NULL REFERENCES contrato (id),
    item_id     BIGINT NOT NULL REFERENCES item (id),
    PRIMARY KEY (contrato_id, item_id)
);

CREATE TABLE evento (
    id              BIGSERIAL    PRIMARY KEY,
    contrato_id     BIGINT       NOT NULL UNIQUE REFERENCES contrato (id),
    nome_parceiro   VARCHAR(120) NOT NULL,
    data_evento     DATE         NOT NULL UNIQUE,
    hora_evento     TIME         NOT NULL,
    cidade          VARCHAR(80)  NOT NULL,
    local_cerimonia VARCHAR(150) NOT NULL,
    local_recepcao  VARCHAR(150),
    local_making_of VARCHAR(150),
    cerimonial      VARCHAR(120)
);

CREATE INDEX ix_contrato_pacote ON contrato (pacote_id);
CREATE INDEX ix_contrato_cliente ON contrato (cliente_id);
