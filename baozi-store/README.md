# Baozi Store — API REST

Projeto acadêmico de API REST para cadastro de clientes, produtos e pedidos com Java 21, Spring Boot, Spring Data JPA e H2.

## 1. Pré-requisitos
- JDK 21 instalado
- Maven instalado (ou Maven Wrapper, se adicionado pela IDE)
- IntelliJ IDEA ou VS Code com suporte a Java

Confira no terminal:
```bash
java -version
mvn -version
```

## 2. Executar
Na pasta raiz do projeto:
```bash
mvn spring-boot:run
```
A API ficará disponível em `http://localhost:8080`.

O banco H2 é em memória: os dados são apagados quando a aplicação é encerrada.

Console H2: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:baozidb`
- User Name: `sa`
- Password: deixe em branco

## 3. Endpoints

| Método | URL | Ação |
|---|---|---|
| POST | /api/clientes | Criar cliente |
| GET | /api/clientes | Listar clientes |
| GET | /api/clientes/{id} | Consultar cliente |
| DELETE | /api/clientes/{id} | Excluir cliente |
| POST | /api/produtos | Criar produto |
| GET | /api/produtos | Listar produtos |
| GET | /api/produtos/{id} | Consultar produto |
| DELETE | /api/produtos/{id} | Excluir produto |
| POST | /api/pedidos | Criar pedido |
| GET | /api/pedidos | Listar pedidos |
| GET | /api/pedidos/{id} | Consultar pedido |
| DELETE | /api/pedidos/{id} | Excluir pedido |

## 4. Testes no Postman

Em todas as requisições POST, selecione **Body > raw > JSON** e informe `Content-Type: application/json`.

### Criar cliente
POST `http://localhost:8080/api/clientes`
```json
{
  "nome": "Ana Souza",
  "clienteDesde": "2026-11-28"
}
```
A data pode ser omitida; nesse caso, o sistema utiliza a data atual.

### Criar produto
POST `http://localhost:8080/api/produtos`
```json
{
  "nome": "Baozi Tradicional",
  "preco": 12.50,
  "estoque": true
}
```
`estoque` é booleano: `true` significa disponível e `false` significa indisponível.

### Criar pedido
POST `http://localhost:8080/api/pedidos`
```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 2
}
```
Use IDs que realmente existam no banco. Crie primeiro o cliente e o produto.

### Listar todos
- GET `http://localhost:8080/api/clientes`
- GET `http://localhost:8080/api/produtos`
- GET `http://localhost:8080/api/pedidos`

### Consultar por ID
- GET `http://localhost:8080/api/clientes/1`
- GET `http://localhost:8080/api/produtos/1`
- GET `http://localhost:8080/api/pedidos/1`

### Excluir
- DELETE `http://localhost:8080/api/clientes/1`
- DELETE `http://localhost:8080/api/produtos/1`
- DELETE `http://localhost:8080/api/pedidos/1`

Observação: não exclua um cliente ou produto que esteja associado a um pedido. Exclua primeiro o pedido.

## 5. O que registrar nas capturas de tela
O enunciado pede evidências no Postman. Salve capturas mostrando:
1. POST de cliente com resposta `201 Created`.
2. POST de produto com resposta `201 Created`.
3. POST de pedido com resposta `201 Created`.
4. GET de listagem de clientes.
5. GET de listagem de produtos.
6. GET de listagem de pedidos.
7. GET por ID (pelo menos uma consulta; recomenda-se uma de cada entidade).

Deixe visíveis na captura o método, a URL, o JSON enviado (quando houver), o status HTTP e a resposta.

## 6. Organização MVC
- `model`: entidades JPA e representação das tabelas.
- `repository`: interfaces de acesso ao banco, com operações CRUD fornecidas pelo JpaRepository.
- `controller`: endpoints HTTP que recebem as requisições e devolvem respostas.
- `dto`: objetos usados para receber e devolver os dados do pedido sem expor diretamente o relacionamento JPA.

## 7. Observações sobre o modelo
- O atributo `estoque` foi mantido como `Boolean`, conforme o DER. Ele representa disponibilidade (sim/não), não quantidade de unidades.
- `Pedido` possui relacionamentos `@ManyToOne` com `Cliente` e `Produto`; as colunas no banco são `cliente_id` e `produto_id`.
- O pedido recebe `clienteId`, `produtoId` e `quantidade` no JSON, conforme o enunciado.
- Não foi implementado PUT, pois é opcional.
