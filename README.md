# Sistema de gerenciamento de usuários em Java

Sistema simples de gerenciamento de usuários via terminal, desenvolvido para praticar e consolidar
os fundamentos de Java e arquitetura em camadas antes de iniciar os estudos com Spring Boot.

## 📋 Funcionalidades

- Cadastrar usuário
- Listar todos os usuários
- Buscar usuário por ID
- Deletar usuário

## 🏗️ Estrutura do projeto

- **User** — modelo/entidade do usuário
- **UserRepository** — responsável pelo armazenamento dos dados
- **UserService** — contém as regras de negócio
- **Main** — interface com o usuário via terminal

## ▶️ Como rodar

1. Clone o repositório:
   git clone https://github.com/ViniciusAlvesSousa/java-crud-console.git

2. Compile os arquivos:
   javac *.java

3. Execute:
   java Main

## 🛠️ Tecnologias

- Java 17.0.8

## 📚 O que aprendi

- Separação de responsabilidades em camadas (Model, Service, Repository)
- Manipulação de listas com ArrayList
- Entrada de dados com Scanner
- Lógica de CRUD sem banco de dados
- Criação de classe record

## 🔜 Próximos passos

- Refazer o projeto utilizando Spring Boot
- Criar uma API REST