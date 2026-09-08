-- V1__Initial_Setup.sql

CREATE TABLE CLINICA (
    id_clinica NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR2(100) NOT NULL,
    cnpj VARCHAR2(20) NOT NULL UNIQUE,
    logradouro VARCHAR2(200)
);

CREATE TABLE TUTOR (
    id_tutor NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR2(100) NOT NULL,
    cpf VARCHAR2(14) NOT NULL UNIQUE,
    telefone VARCHAR2(20)
);

CREATE TABLE VETERINARIO (
    id_veterinario NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR2(100) NOT NULL,
    crmv VARCHAR2(20) NOT NULL UNIQUE,
    telefone VARCHAR2(20)
);

CREATE TABLE PET (
    id_pet NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nome VARCHAR2(100) NOT NULL,
    especie VARCHAR2(50) NOT NULL,
    cor VARCHAR2(30),
    idade NUMBER,
    peso NUMBER,
    id_tutor NUMBER NOT NULL,
    CONSTRAINT fk_pet_tutor FOREIGN KEY (id_tutor) REFERENCES TUTOR(id_tutor)
);

CREATE TABLE PRONTUARIO (
    id_prontuario NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    diagnostico VARCHAR2(500),
    data_registro DATE
);

CREATE TABLE CONSULTA (
    id_consulta NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_veterinario NUMBER NOT NULL,
    id_pet NUMBER NOT NULL,
    id_clinica NUMBER NOT NULL,
    id_prontuario NUMBER,
    data_consulta TIMESTAMP NOT NULL,
    status VARCHAR2(20),
    CONSTRAINT fk_consulta_vet FOREIGN KEY (id_veterinario) REFERENCES VETERINARIO(id_veterinario),
    CONSTRAINT fk_consulta_pet FOREIGN KEY (id_pet) REFERENCES PET(id_pet),
    CONSTRAINT fk_consulta_clinica FOREIGN KEY (id_clinica) REFERENCES CLINICA(id_clinica),
    CONSTRAINT fk_consulta_prontuario FOREIGN KEY (id_prontuario) REFERENCES PRONTUARIO(id_prontuario)
);


