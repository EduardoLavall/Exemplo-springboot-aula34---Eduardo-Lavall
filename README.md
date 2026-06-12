# Aula 34 - Spring Boot

Este repositorio contem:

- os PDFs originais da aula
- a documentacao resumida em [DOCUMENTACAO_AULA34.md](/c:/Users/Eduardo/Documents/GitHub/Exemplo%20springboot%20aula34%20-%20Eduardo%20Lavall/DOCUMENTACAO_AULA34.md)
- o projeto Spring Boot em `aula34-springboot`

## Projeto implementado

Os endpoints pedidos no exercicio estao implementados em:

- [ExercicioController.java](/c:/Users/Eduardo/Documents/GitHub/Exemplo%20springboot%20aula34%20-%20Eduardo%20Lavall/aula34-springboot/src/main/java/br/edu/ufn/aula34/ExercicioController.java)

Endpoints disponiveis:

- `GET /nome`
- `GET /cpf`
- `GET /endereco`
- `GET /soma?a=10&b=20`

## Como executar

Entre na pasta do projeto:

```powershell
cd .\aula34-springboot
```

Execute a aplicacao:

```powershell
.\mvnw.cmd spring-boot:run
```

A aplicacao vai subir em `http://localhost:8080`.

## Como testar

No navegador ou no Postman:

- `http://localhost:8080/nome`
- `http://localhost:8080/cpf`
- `http://localhost:8080/endereco`
- `http://localhost:8080/soma?a=10&b=20`

## Como rodar os testes

```powershell
cd .\aula34-springboot
.\mvnw.cmd test
```

## Observacao

O projeto foi criado com Spring Boot 3.5.0 e Java 21.
