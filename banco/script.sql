-- PROJETO FINAL

create database projeto_final;


--select * from sexo;
--update sexo set nomesexo = 'teste' where codsexo = 1;
--sexo={codsexo, nomesexo}
create table sexo(
    codsexo serial primary key,
    nomesexo varchar(9) not null unique
);

--cidade={codcidade, nomecidade}
create table cidade(
    codcidade serial primary key,
    nomecidade varchar(80) not null
);

-- rua={codrua, nomerua}
create table rua(
    codrua serial primary key,
    nomerua varchar(80) not null unique
);

-- bairro = {codbairro, nomebairro}
create table bairro(
    codbairro serial primary key,
    nomebairro varchar(80) not null unique
);

-- cep ={codcep, numerocep}
create table cep(
    codcep serial primary key,
    numerocep char(9) not null unique
);

-- uf={coduf, nomeuf, sigla}
create table uf(
    coduf serial primary key,
    nomeuf varchar(80) not null unique,
    sigla char(2) not null unique
);
-- cliente = {codcliente, nomecliente, codsexofk, rg, cpf, codcidadefk, codruafk, codbairrofk, codcepfk, coduffk, numerocasa}

--create domain teste varchar(80) not null;

create table cliente(
    codcliente serial primary key,
    nomecliente varchar(80) not null,
    codsexofk integer references sexo(codsexo) match simple on delete cascade on update cascade,
    rg varchar(10) not null,
    cpf char(14) not null unique,
    codcidadefk integer references cidade(codcidade) match simple on delete cascade on update cascade,
    codruafk integer references rua(codrua) match simple on delete cascade on update cascade,
    codbairrofk integer references bairro(codbairro) match simple on delete cascade on update cascade,
    codcepfk integer references cep(codcep) match simple on delete cascade on update cascade,
    coduffk integer references uf(coduf) match simple on delete cascade on update cascade,
    numerocasa varchar(10) not null
);

-- marca = {codmarca, nomemarca}
create table marca(
    codmarca serial primary key,
    nomemarca varchar(80) not null unique
);

-- tipo = {codtipo, nometipo}
create table tipo(
    codtipo serial primary key,
    nometipo varchar(80) not null unique
);

-- produto = {codproduto, nomeproduto, codmarcafk, codtipofk, quantidade, valor}
create table produto(
    codproduto serial primary key,
    nomeproduto varchar(80) not null,
    codmarcafk integer references marca(codmarca) match simple on delete cascade on update cascade,
    codtipofk integer references tipo(codtipo) match simple on delete cascade on update cascade,
    quantidade numeric(10,2) not null check(quantidade >=0),
    valor numeric(10,2) not null check (valor >= 0) 
);

--venda = {codvenda, codclientefk, datavenda}
create table venda(
    codvenda serial primary key,
    codclientefk integer references cliente(codcliente) match simple on delete cascade on update cascade,
    datavenda date not null
);

-- vendaproduto={#(codvendafk, codprodutofk), quantidadev, valorv}
create table vendaproduto(
    codvendafk integer references venda(codvenda) match simple on delete cascade on update cascade,
    codprodutofk integer references produto(codproduto) match simple on delete cascade on update cascade,
    quantidadev numeric(10,2) not null,
    valorv numeric(10,2) not null,
    constraint pk_composta primary key (codvendafk, codprodutofk)
);

-- situacao = {codsituacao, nomesituacao}
create table situacao(
    codsituacao serial primary key,
    nomesituacao varchar(80) not null unique
);

--parcela = {codparcela, valorparcela, datavencimento, codsituacaofk, codvendafk}
create table parcela(
    codparcela serial primary key,
    valorparcela numeric(10,2) not null,
    datavencimento date not null,
    codsituacaofk integer references situacao(codsituacao) match simple on delete cascade on update cascade,
    codvendafk integer references venda(codvenda) match simple on delete cascade on update cascade
);

-- usuario = {codusuario, nomeusuario, login, senha, perfil}
-- a senha fica gravada com md5
create table usuario(
    codusuario serial primary key,
    nomeusuario varchar(80) not null,
    login varchar(30) not null unique,
    senha varchar(32) not null,
    perfil varchar(15) not null check (perfil in ('ADMINISTRADOR', 'VENDEDOR'))
);

-- usuario padrão para entrar no sistema: login admin / senha admin
insert into usuario(nomeusuario, login, senha, perfil) values ('Administrador', 'admin', md5('admin'), 'ADMINISTRADOR');

