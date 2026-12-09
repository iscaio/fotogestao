CREATE TABLE usuario (
    id            BIGSERIAL    PRIMARY KEY,
    nome_completo VARCHAR(120) NOT NULL,
    email         VARCHAR(120) NOT NULL UNIQUE,
    senha         VARCHAR(100) NOT NULL
);

CREATE TABLE permissao (
    id         BIGSERIAL   PRIMARY KEY,
    nome       VARCHAR(20) NOT NULL,
    usuario_id BIGINT      NOT NULL REFERENCES usuario (id),
    CONSTRAINT uk_permissao_usuario UNIQUE (usuario_id, nome)
);
