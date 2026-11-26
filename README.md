# Feirão Veicular

## Sobre o projeto

O Feirão Veicular é um sistema desktop desenvolvido como projeto acadêmico na disciplina de Programação Orientada a Objetos (POO), durante a graduação na Facens.

O projeto tem como objetivo aplicar, na prática, os conceitos de orientação a objetos por meio de um sistema de gerenciamento de clientes e veículos, permitindo identificar veículos compatíveis com as preferências de cada cliente.

## Funcionalidades

- Cadastro, consulta, alteração e exclusão de clientes.
- Cadastro, consulta, alteração e exclusão de carros e motocicletas.
- Busca de veículos por tipo e faixa de preço desejada pelo cliente.
- Interface gráfica com Java Swing.
- Tratamento de exceções e validação de dados.
- Persistência de dados por meio de serialização de objetos.
- Armazenamento local na pasta Documentos/feiraoVeicular.

## Tecnologias utilizadas

- Java
- Java Swing
- Apache NetBeans
- Java Collections Framework
- Java Object Serialization
- Arquitetura MVC (Model-View-Controller)

## Conceitos aplicados

- Classes e objetos
- Encapsulamento
- Herança
- Polimorfismo
- Abstração
- Sobrescrita de métodos
- Classes abstratas
- Enumerações
- Interfaces
- Tratamento de exceções
- Serialização e desserialização de objetos
- Operações CRUD

## Arquitetura do projeto

O sistema utiliza o padrão MVC, separando as responsabilidades em três camadas:

- **Model:** entidades, regras de negócio, gerenciamento dos dados e persistência.
- **Controller:** comunicação entre a interface e o Model.
- **View:** interação com o usuário por meio da interface gráfica ou do console.

## Como executar

Requisitos: JDK 11 ou superior.

Abra o projeto no Apache NetBeans e execute a classe `TelaPrincipal`, localizada no pacote `View`.

Também é possível executar a versão de console por meio da classe `Main`.

## Finalidade acadêmica

Este projeto foi desenvolvido com finalidade educacional, buscando consolidar os conhecimentos adquiridos na disciplina de Programação Orientada a Objetos e aplicar boas práticas de organização e desenvolvimento de software.

## Autor

Lucas Proença Batista

Projeto acadêmico — Facens.
