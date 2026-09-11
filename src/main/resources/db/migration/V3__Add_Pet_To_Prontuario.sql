-- Vincula o prontuário ao pet para o aplicativo mobile gravar o animal atendido.
ALTER TABLE PRONTUARIO ADD id_pet NUMBER;
ALTER TABLE PRONTUARIO ADD CONSTRAINT fk_prontuario_pet FOREIGN KEY (id_pet) REFERENCES PET(id_pet);
