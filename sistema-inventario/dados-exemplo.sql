-- Script SQL para popular o banco de dados com dados de exemplo
-- Sistema de Inventário

USE inventario_api;

-- Inserir categorias de exemplo
INSERT INTO categoria (nome_categoria) VALUES
('Elétrica'),
('Mecânica'),
('Predial'),
('Refrigeração'),
('Uso Geral');

-- Inserir produtos de exemplo (alguns exemplos)
INSERT INTO produto (idProduto, descricao, maquina, subconjunto, quantidade_maquina, cod_fabricante, idcategoria) VALUES
('PROD001', 'Parafuso M6x20', 'Máquina A', 'Conjunto 1', 100, 'FAB-001', 2),
('PROD002', 'Resistência 220V', 'Máquina B', 'Conjunto Elétrico', 50, 'FAB-002', 1),
('PROD003', 'Filtro de Ar', 'Máquina C', 'Sistema de Ventilação', 25, 'FAB-003', 4),
('PROD004', 'Tinta Branca 18L', NULL, NULL, 10, 'FAB-004', 3),
('PROD005', 'Rolamento 6205', 'Máquina A', 'Eixo Principal', 30, 'FAB-005', 2),
('PROD006', 'Cabo Elétrico 2,5mm', NULL, NULL, 500, 'FAB-006', 1),
('PROD007', 'Válvula Solenoide', 'Máquina D', 'Sistema Hidráulico', 15, 'FAB-007', 2),
('PROD008', 'Compressor 1HP', 'Máquina E', 'Sistema de Refrigeração', 5, 'FAB-008', 4),
('PROD009', 'Chave de Fenda', NULL, NULL, 20, 'FAB-009', 5),
('PROD010', 'Luva PVC 25mm', NULL, NULL, 200, 'FAB-010', 3);

-- Nota: Para inserir usuários, é necessário que as senhas sejam criptografadas pelo BCrypt
-- Os usuários devem ser cadastrados através da interface web do sistema
-- Exemplo de senha criptografada para "senha123": $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy

-- Exemplo de usuário (senha: senha123)
-- IMPORTANTE: Use o formulário de cadastro da aplicação para criar usuários reais
INSERT INTO usuario (nome_usuario, email_usuario, senha) VALUES
('Administrador', 'admin@inventario.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy');

-- Movimentações de exemplo (após criar usuário)
-- Estas movimentações serão inseridas automaticamente quando você registrar através do sistema
-- INSERT INTO movimentacao (idProduto, tipo_movimentacao, quantidade, data_movimentacao, idusuario, observacao) VALUES
-- ('PROD001', 'ENTRADA', 50, NOW(), 1, 'Compra inicial'),
-- ('PROD002', 'ENTRADA', 30, NOW(), 1, 'Reposição de estoque'),
-- ('PROD003', 'SAIDA', 10, NOW(), 1, 'Manutenção preventiva');

-- Verificar dados inseridos
SELECT 'Categorias cadastradas:' AS Info;
SELECT * FROM categoria;

SELECT 'Produtos cadastrados:' AS Info;
SELECT * FROM produto;

SELECT 'Usuários cadastrados:' AS Info;
SELECT idusuario, nome_usuario, email_usuario FROM usuario;
