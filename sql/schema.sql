DROP DATABASE IF EXISTS treinos_db;
CREATE DATABASE treinos_db;
USE treinos_db;

CREATE TABLE aluno (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    data_nascimento DATE NOT NULL,
    peso DECIMAL(5,2) NOT NULL,
    altura DECIMAL(3,2) NOT NULL
);

CREATE TABLE exercicio (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    grupo_muscular VARCHAR(50) NOT NULL,
    descricao VARCHAR(255)
);

CREATE TABLE ficha_treino (
    id INT AUTO_INCREMENT PRIMARY KEY,
    aluno_id INT NOT NULL,
    nome VARCHAR(50) NOT NULL,
    objetivo VARCHAR(100),
    data_inicio DATE NOT NULL,
    FOREIGN KEY (aluno_id) REFERENCES aluno(id) ON DELETE CASCADE
);

-- tabela que liga a ficha aos exercícios
CREATE TABLE ficha_exercicio (
    ficha_id INT NOT NULL,
    exercicio_id INT NOT NULL,
    series INT NOT NULL,
    repeticoes INT NOT NULL,
    carga DECIMAL(6,2) DEFAULT 0,
    ordem INT NOT NULL,
    PRIMARY KEY (ficha_id, exercicio_id),
    FOREIGN KEY (ficha_id) REFERENCES ficha_treino(id) ON DELETE CASCADE,
    FOREIGN KEY (exercicio_id) REFERENCES exercicio(id)
);

INSERT INTO aluno (nome, email, data_nascimento, peso, altura) VALUES
('Ana Souza', 'ana@email.com', '2001-04-12', 62.5, 1.65),
('Bruno Lima', 'bruno@email.com', '1998-09-30', 81, 1.80),
('Carla Mendes', 'carla@email.com', '2003-01-22', 55.3, 1.60);

INSERT INTO exercicio (nome, grupo_muscular, descricao) VALUES
('Supino reto', 'Peito', 'Barra livre no banco reto'),
('Crucifixo com halter', 'Peito', NULL),
('Puxada frontal', 'Costas', 'Pegada aberta'),
('Remada curvada', 'Costas', NULL),
('Agachamento livre', 'Pernas', NULL),
('Leg press 45', 'Pernas', NULL),
('Desenvolvimento', 'Ombros', 'Com halteres'),
('Rosca direta', 'Bíceps', 'Barra W'),
('Tríceps pulley', 'Tríceps', NULL);

INSERT INTO ficha_treino (aluno_id, nome, objetivo, data_inicio) VALUES
(1, 'Treino A', 'Hipertrofia', '2026-11-01'),
(1, 'Treino B', 'Hipertrofia', '2026-11-01'),
(2, 'Treino A', 'Força', '2026-11-15');

INSERT INTO ficha_exercicio (ficha_id, exercicio_id, series, repeticoes, carga, ordem) VALUES
(1, 1, 4, 10, 30, 1),
(1, 3, 4, 12, 35, 2),
(1, 7, 3, 12, 8, 3),
(2, 5, 4, 10, 40, 1),
(2, 6, 4, 12, 120, 2),
(3, 1, 5, 5, 80, 1),
(3, 4, 5, 5, 60, 2);