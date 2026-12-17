-- dados para testar o sistema (rodar depois do script.sql)

insert into sexo(nomesexo) values ('Masculino'), ('Feminino');
insert into cidade(nomecidade) values ('Jales'), ('Fernandópolis'), ('Santa Fé do Sul');
insert into rua(nomerua) values ('Rua Sete'), ('Av. Francisco Jalles'), ('Rua Dois');
insert into bairro(nomebairro) values ('Centro'), ('Jardim Paulista'), ('Vila Maria');
insert into cep(numerocep) values ('15700-000'), ('15600-000'), ('15775-000');
insert into uf(nomeuf, sigla) values ('São Paulo', 'SP'), ('Minas Gerais', 'MG'), ('Mato Grosso do Sul', 'MS');

insert into cliente(nomecliente, codsexofk, rg, cpf, codcidadefk, codruafk, codbairrofk, codcepfk, coduffk, numerocasa) values
('Ana Paula Souza', 2, '12.345.678', '111.222.333-44', 1, 1, 1, 1, 1, '120'),
('Bruno Henrique Lima', 1, '23.456.789', '222.333.444-55', 2, 2, 2, 2, 1, '45'),
('Carla Mendes', 2, '34.567.890', '333.444.555-66', 3, 3, 3, 3, 1, '987');

insert into marca(nomemarca) values ('Dell'), ('Logitech'), ('Samsung');
insert into tipo(nometipo) values ('Notebook'), ('Periférico'), ('Monitor');

insert into produto(nomeproduto, codmarcafk, codtipofk, quantidade, valor) values
('Notebook Inspiron 15', 1, 1, 10, 3500.00),
('Mouse sem fio', 2, 2, 50, 59.90),
('Teclado USB', 2, 2, 30, 89.90),
('Monitor 24 polegadas', 3, 3, 8, 899.00);

insert into situacao(nomesituacao) values ('ABERTA'), ('PAGA');

-- usuario vendedor (senha 1234)
insert into usuario(nomeusuario, login, senha, perfil) values ('Maria Vendedora', 'maria', md5('1234'), 'VENDEDOR');
