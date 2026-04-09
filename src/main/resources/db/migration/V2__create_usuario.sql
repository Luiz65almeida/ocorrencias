CREATE TABLE usuario (
    cod_usuario  BIGSERIAL PRIMARY KEY,
    nme_usuario  VARCHAR(100) NOT NULL UNIQUE,
    dsc_senha    VARCHAR(255) NOT NULL,
    dta_criacao  TIMESTAMP    NOT NULL DEFAULT NOW()
);