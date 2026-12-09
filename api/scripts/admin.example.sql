-- =====================================================================
-- CRIAÇÃO DO ADMINISTRADOR (rodar UMA vez, direto no banco)
-- 1. Copie este arquivo para scripts/admin.sql (não vai pro Git)
-- 2. Troque nome, e-mail e senha
-- 3. Rode com:
--    docker exec -i fotogestao-db psql -U fotogestao -d fotogestao < scripts/admin.sql
-- 4. Depois de rodar, pode apagar o admin.sql
-- =====================================================================

-- Extensão do Postgres que gera o hash BCrypt (mesmo formato do Spring)
CREATE EXTENSION IF NOT EXISTS pgcrypto;

WITH novo_admin AS (
    INSERT INTO usuario (nome_completo, email, senha)
    VALUES (
        'Seu Nome Completo',
        lower('seu-email@exemplo.com'),
        crypt('SUA_SENHA_FORTE_AQUI', gen_salt('bf', 10))
    )
    RETURNING id
)
INSERT INTO permissao (nome, usuario_id)
SELECT 'ADMIN', id FROM novo_admin;
