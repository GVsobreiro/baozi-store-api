
# Baozi Store API

## Sobre o projeto

Este projeto faz parte do trabalho prático da disciplina de Desenvolvimento Web Back-End do curso de Análise e Desenvolvimento de Sistemas da UNINTER.

A proposta foi desenvolver uma API REST para uma loja fictícia chamada Baozi Store, permitindo cadastrar, consultar e excluir produtos, clientes e pedidos.

Durante o desenvolvimento, pude colocar em prática os conhecimentos adquiridos na disciplina, principalmente sobre Java, Spring Boot, integração com banco de dados e funcionamento de uma API REST.

## Tecnologias utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Postman
- Visual Studio Code
- Git e GitHub

## Funcionamento da aplicação

A aplicação foi dividida em três partes principais: produtos, clientes e pedidos.

Os dados são armazenados no banco MySQL, e as requisições são realizadas utilizando os métodos HTTP POST, GET e DELETE.

O projeto também foi organizado em três camadas: Model, Repository e Controller, facilitando a organização e a manutenção do código.

### Produtos

| Método | Endpoint | Função |
|---|---|---|
| POST | /produtos | Cadastrar produto |
| GET | /produtos | Listar produtos |
| GET | /produtos/{id} | Buscar produto por ID |
| DELETE | /produtos/{id} | Excluir produto |

### Clientes

| Método | Endpoint | Função |
|---|---|---|
| POST | /clientes | Cadastrar cliente |
| GET | /clientes | Listar clientes |
| GET | /clientes/{id} | Buscar cliente por ID |
| DELETE | /clientes/{id} | Excluir cliente |

### Pedidos

| Método | Endpoint | Função |
|---|---|---|
| POST | /pedidos | Cadastrar pedido |
| GET | /pedidos | Listar pedidos |
| GET | /pedidos/{id} | Buscar pedido por ID |
| DELETE | /pedidos/{id} | Excluir pedido |

## Como executar

Para executar o projeto, é necessário ter o Java 17 e o MySQL instalados.

Primeiro, crie um banco de dados com o nome baozi_store. Depois, configure o usuário do MySQL no arquivo application.properties e informe a senha por meio da variável de ambiente DB_PASSWORD.

Com as configurações realizadas, abra o terminal na pasta do projeto e execute:

    .\mvnw.cmd spring-boot:run

A aplicação estará disponível em:

http://localhost:8080

## Testes realizados

Utilizei o Postman para testar as requisições da API e verificar se os cadastros, consultas e exclusões estavam funcionando corretamente.

Também utilizei o MySQL Workbench para conferir os dados no banco.

## Considerações finais

O desenvolvimento deste trabalho me ajudou a entender melhor como funciona uma aplicação back-end, desde a criação das classes em Java até a comunicação com o banco de dados e os testes da API.

## Autor

Gabriel Viegas Sobreiro
RU: 5340918

Estudante de Análise e Desenvolvimento de Sistemas - UNINTER.
