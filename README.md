LiterAlura - Catálogo de Livros

O LiterAlura é uma aplicação Java que permite buscar livros através de uma API pública, armazenar os dados em um banco de dados e consultar informações sobre livros e autores através de um menu interativo no console.

O projeto foi desenvolvido utilizando Java 21, Spring Boot, Spring Data JPA e PostgreSQL, com consumo de dados da API Gutendex.


 Funcionalidades

O sistema oferece um menu com as seguintes opções:

1. Buscar livro pelo título

   * Consulta a API Gutendex
   * Converte o JSON retornado
   * Salva o livro e autor no banco de dados

2. Listar livros registrados

   * Exibe todos os livros salvos no banco

3. Listar autores registrados

   * Mostra todos os autores cadastrados

4. Listar autores vivos em determinado ano

   * Retorna autores que estavam vivos no ano informado

5. Listar livros por idioma

   * Filtra livros armazenados pelo idioma


 Tecnologias Utilizadas

* Java 21
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Jackson (JSON)
* API Gutendex
* Maven


 Estrutura do Projeto

literalura
│
├── dto          # Objetos para conversão do JSON da API
├── model        # Entidades JPA (Autor e Livro)
├── repository   # Interfaces de acesso ao banco
├── service      # Consumo da API e conversão de dados
├── principal    # Menu e regras da aplicação
│
└── LiteraluraApplication.java


Como Executar o Projeto

1. Clonar o repositório
2. Criar o banco de dados literalura no PostgreSQL
3. Configurar usuário e senha no application.properties
4. Executar a aplicação

 Objetivo do Projeto

Este projeto foi desenvolvido com o objetivo de praticar:

* Consumo de APIs REST
* Manipulação de JSON
* Persistência de dados com JPA
* Estruturação de projetos com Spring Boot
* Consultas e filtros em banco de dados

* Experiencia com esse projeto, tive dificuldades de rodar o projeto pronto depois de feito ,pois crie a pasta como literatura e vinha buscar como literalura,
* ate descobrir perdi o o projeto e tive que refazer novamente, ai tive que pedir ajuda no chatGPT para entregar de forma mais rapido cada class. e outro desafio foi trazer
* a busca para portugues e ingles. 
