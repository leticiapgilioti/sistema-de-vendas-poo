# 🛒 Sistema de Vendas — Projeto Final de POO

Sistema desktop de vendas feito em **Java (Swing)** com banco **PostgreSQL**, desenvolvido como projeto final da disciplina de **Programação Orientada a Objetos** do curso de ADS da **Fatec Jales**.

## ✨ Funcionalidades
- 🔐 Login com controle de acesso (perfis **Administrador** e **Vendedor**) e bloqueio após 3 tentativas erradas
- 👥 Cadastro de clientes com endereço completo (rua, bairro, cidade, CEP, UF)
- 📦 Cadastro de produtos, marcas e tipos
- 🧾 Venda de produtos com geração de parcelas
- 💰 Baixa de parcelas
- 📊 Relatórios de vendas e de parcelas
- 👤 Cadastro de usuários (senhas salvas com hash MD5 no banco)

## 🛠️ Tecnologias
![Java](https://img.shields.io/badge/Java_17-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=flat-square&logo=postgresql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![NetBeans](https://img.shields.io/badge/NetBeans-1B6AC6?style=flat-square&logo=apachenetbeanside&logoColor=white)

## 🗂️ Organização (padrão MVC)
```
src/main/java/
├── model/       → classes que representam os dados (Cliente, Produto, Venda...)
├── controller/  → regras e acesso ao banco (CCliente, CProduto, CVenda...)
├── view/        → telas em Swing (CadCliente, CadVenda, Login...)
└── conexao/     → conexão com o PostgreSQL
banco/
├── script.sql        → cria as tabelas
└── inserts_teste.sql → dados de exemplo
```

## ▶️ Como rodar
1. Instale o **JDK 17+**, o **PostgreSQL** e o **NetBeans**
2. No pgAdmin, crie um banco chamado `projeto_final` e rode `banco/script.sql` e depois `banco/inserts_teste.sql`
3. Configure as variáveis de ambiente com o usuário e a senha do seu PostgreSQL:
   - `DB_USUARIO` (padrão: `postgres`)
   - `DB_SENHA`
   
   > No NetBeans: botão direito no projeto → **Properties → Run → Environment**
4. Abra o projeto no NetBeans (**File → Open Project**), faça **Clean and Build** e rode com **F6**
5. Entre com o usuário de teste: **admin / admin**

## 👩‍💻 Autora
Feito por **Letícia** — [GitHub](https://github.com/leticiapgilioti)
