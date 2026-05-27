USE vex_db;

INSERT INTO usuarios (nome, login, senha_hash, papel)
VALUES
('Administrador VEX', 'admin', 'senha_teste_123', 'ADMINISTRADOR'),
('Operador VEX', 'operador', 'senha_teste_123', 'OPERADOR')
ON DUPLICATE KEY UPDATE
    nome = VALUES(nome),
    papel = VALUES(papel);

INSERT INTO tarifas (nome, valor_hora, valor_fracao, tolerancia_minutos, ativa)
SELECT 'Tarifa padrão', 10.00, 5.00, 10, TRUE
WHERE NOT EXISTS (
    SELECT 1 FROM tarifas WHERE nome = 'Tarifa padrão'
);