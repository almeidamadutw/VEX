USE vex_db;

CREATE OR REPLACE VIEW vw_bi_movimentacao AS
SELECT
    rp.id AS registro_id,
    v.placa,
    v.modelo,
    v.cor,
    v.tipo_cliente,
    rp.data_entrada,
    rp.data_saida,
    DATE(rp.data_entrada) AS data_movimento,
    HOUR(rp.data_entrada) AS hora_entrada,
    rp.tempo_minutos,
    rp.valor_calculado,
    rp.valor_pago,
    rp.status
FROM registros_permanencia rp
JOIN veiculos v ON v.id = rp.veiculo_id;

CREATE OR REPLACE VIEW vw_bi_faturamento AS
SELECT
    p.id AS pagamento_id,
    rp.id AS registro_id,
    v.placa,
    p.forma_pagamento,
    p.valor,
    DATE(p.pago_em) AS data_pagamento,
    HOUR(p.pago_em) AS hora_pagamento
FROM pagamentos p
JOIN registros_permanencia rp ON rp.id = p.registro_id
JOIN veiculos v ON v.id = rp.veiculo_id;

CREATE OR REPLACE VIEW vw_bi_ocupacao_atual AS
SELECT
    COUNT(*) AS veiculos_no_patio
FROM registros_permanencia
WHERE status = 'ABERTO';