-- Inserindo 2 usuários de exemplo
INSERT INTO usuarios (nome, email, area_atuacao, nivel_carreira, data_cadastro)
VALUES ('Ana Silva', 'ana.silva@email.com', 'Desenvolvimento', 'Junior', '2025-10-01');

INSERT INTO usuarios (nome, email, area_atuacao, nivel_carreira, data_cadastro)
VALUES ('Bruno Costa', 'bruno.costa@email.com', 'Data Science', 'Pleno', '2025-11-05');

-- Inserindo 2 trilhas de aprendizagem de exemplo
INSERT INTO trilhas (nome, descricao, nivel, carga_horaria, foco_principal)
VALUES ('IA para Devs', 'Fundamentos de IA para desenvolvedores', 'INICIANTE', 40, 'IA');

INSERT INTO trilhas (nome, descricao, nivel, carga_horaria, foco_principal)
VALUES ('DevOps Essentials', 'Cultura e ferramentas DevOps', 'INTERMEDIARIO', 60, 'DevOps');