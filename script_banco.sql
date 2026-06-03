-- ============================================================
-- Locadora de Jogos - Treino SAEP
--- ============================================================

-- Equivalente a: vw_estoque → view_locadora
CREATE OR REPLACE VIEW view_locadora AS
SELECT
    j.id,
    j.nome,
    j.categoria,
    j.plataforma,
    j.quantidade,
    j.valor_aluguel,
    (j.quantidade * j.valor_aluguel) AS valor_total_disponivel
FROM jogo j;
