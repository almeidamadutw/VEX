CREATE DATABASE IF NOT EXISTS vex_db;
USE vex_db;

CREATE TABLE IF NOT EXISTS usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    login VARCHAR(80) NOT NULL UNIQUE,
    senha_hash VARCHAR(255) NOT NULL,
    papel ENUM('OPERADOR', 'ADMINISTRADOR') NOT NULL,
    ativo BOOLEAN DEFAULT TRUE,
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS veiculos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    placa VARCHAR(10) NOT NULL UNIQUE,
    modelo VARCHAR(80) NOT NULL,
    cor VARCHAR(40) NOT NULL,
    tipo_cliente ENUM('ROTATIVO', 'MENSALISTA') DEFAULT 'ROTATIVO',
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS tarifas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(80) NOT NULL,
    valor_hora DECIMAL(10,2) NOT NULL,
    valor_fracao DECIMAL(10,2) NOT NULL,
    tolerancia_minutos INT DEFAULT 0,
    ativa BOOLEAN DEFAULT TRUE,
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS registros_permanencia (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    veiculo_id BIGINT NOT NULL,
    usuario_entrada_id BIGINT NOT NULL,
    usuario_saida_id BIGINT NULL,
    data_entrada DATETIME NOT NULL,
    data_saida DATETIME NULL,
    tempo_minutos INT NULL,
    valor_calculado DECIMAL(10,2) NULL,
    valor_pago DECIMAL(10,2) NULL,
    status ENUM('ABERTO', 'FINALIZADO', 'CANCELADO') DEFAULT 'ABERTO',
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (veiculo_id) REFERENCES veiculos(id),
    FOREIGN KEY (usuario_entrada_id) REFERENCES usuarios(id),
    FOREIGN KEY (usuario_saida_id) REFERENCES usuarios(id)
);

CREATE TABLE IF NOT EXISTS pagamentos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    registro_id BIGINT NOT NULL,
    forma_pagamento ENUM('DINHEIRO', 'PIX', 'CARTAO_DEBITO', 'CARTAO_CREDITO') NOT NULL,
    valor DECIMAL(10,2) NOT NULL,
    pago_em DATETIME NOT NULL,

    FOREIGN KEY (registro_id) REFERENCES registros_permanencia(id)
);

CREATE TABLE IF NOT EXISTS logs_auditoria (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    usuario_id BIGINT NULL,
    acao VARCHAR(120) NOT NULL,
    entidade VARCHAR(80) NOT NULL,
    entidade_id BIGINT NULL,
    descricao TEXT,
    criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (usuario_id) REFERENCES usuarios(id)
);