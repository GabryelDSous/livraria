# 📚 Book API

API REST desenvolvida com Java e Spring Boot, com foco em boas práticas de arquitetura, uso de DTOs, mapeamento JPA e separação de responsabilidades.

Este projeto foi criado com o objetivo de demonstrar conhecimentos técnicos em desenvolvimento backend com Java.

## 🚀 Técnicas e conceitos aplicados

- Arquitetura em camadas (Controller, Service, Repository)
- Uso de DTOs para entrada e saída de dados
- Mapeamento de relacionamentos com JPA/Hibernate
- Conversão de objetos com Mapper dedicado
- Validações de dados e regras de negócio
- Tratamento de exceções customizadas
- Boas práticas de organização de código

## 🧱 Arquitetura do projeto

O projeto segue uma arquitetura em camadas, onde cada camada possui responsabilidades bem definidas, evitando acoplamento excessivo e facilitando manutenção e testes.

## 📂 Organização dos pacotes

- `controller` → Endpoints REST
- `service` → Regras de negócio
- `repository` → Acesso a dados
- `dto` → Objetos de transferência
- `mapper` → Conversão entre DTOs e Entities
- `model` → Entidades JPA

## 🔄 Fluxo de uma requisição

1. Controller recebe a requisição HTTP
2. Service aplica regras de negócio
3. Repository acessa o banco de dados
4. Mapper converte os dados para DTO
5. Controller retorna a resposta

## ⚠️ Regras arquiteturais

- Controllers não acessam repositories diretamente
- Services não retornam Entities
- Mappers não possuem regras de negócio
- Entities não são expostas na API

## 🧠 Decisões técnicas

- Uso de DTOs para evitar acoplamento entre API e camada de persistência
- Separação de Mapper para centralizar conversões
- Uso de exceções customizadas para padronizar erros
- FetchType.LAZY para evitar carregamentos desnecessários