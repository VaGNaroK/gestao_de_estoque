# Sistema Automotivo - Gestão de Estoque de Veículos

## Sobre o Projeto
O objetivo deste projeto é desenvolver um sistema de API REST para resolver a desorganização enfrentada por concessionárias na gestão de seus estoques de veículos. A aplicação substitui controles manuais por uma ferramenta eficiente que permite registrar, atualizar, remover e consultar informações completas dos carros disponíveis no pátio.

## Tecnologias Utilizadas
* **Java 17:** Linguagem principal orientada a objetos.
* **Spring Boot 3.2.4:** Framework para criação ágil da API REST.
* **Spring Data JPA / Hibernate:** Mapeamento objeto-relacional (ORM) e persistência de dados.
* **MySQL:** Banco de dados relacional.
* **Swagger (Springdoc OpenAPI):** Geração automática de interface gráfica para documentação e testes da API.
* **Maven:** Gerenciador de dependências.

## Arquitetura e POO
O projeto foi desenvolvido seguindo o padrão **MVC (Model-View-Controller)** adaptado para APIs, aplicando rigorosamente os pilares da Programação Orientada a Objetos:
* **Model:** Classes (`Marca`, `Modelo`, `Veiculo`) que representam as entidades do mundo real e espelham as tabelas do banco de dados. Os atributos são protegidos através de **Encapsulamento** (`private`), com acesso exclusivo via Getters e Setters.
* **Repository:** Interfaces responsáveis pela comunicação direta com o banco de dados MySQL, isolando a lógica de acesso a dados.
* **Controller:** Classes que atuam como "garçons", recebendo as requisições HTTP da internet ou do Swagger, processando a lógica e retornando as respostas.

## Como Configurar e Executar

### Pré-requisitos
* Java JDK 17+ instalado.
* Banco de dados MySQL instalado e rodando.
* IDE de sua preferência (IntelliJ IDEA, Eclipse, VS Code).

### 1. Configuração do Banco de Dados
Antes de rodar a aplicação, abra o terminal do seu MySQL e crie o banco de dados executando o seguinte comando:

```sql
CREATE DATABASE estoque_veiculos_db;
```

*(Caso o seu usuário ou senha do MySQL sejam diferentes de `root`, lembre-se de atualizar as credenciais no arquivo `src/main/resources/application.properties` antes de rodar).*

### 2. Rodando o Projeto
Importe o projeto na sua IDE como um projeto **Maven**. 
Aguarde o Maven baixar as dependências (`pom.xml`) e execute a classe principal `GestaoEstoqueApplication.java`.
O Spring Boot iniciará o servidor Tomcat embutido na porta `8080`.

## Interface Visual e Testes (Swagger)
Para atender ao requisito de usabilidade com uma interface totalmente intuitiva, a API conta com o Swagger integrado. 
Com a aplicação rodando, abra o seu navegador e acesse:

 **http://localhost:8080/swagger-ui/index.html**

Através desta tela, é possível:
1. **Cadastrar Marcas:** Rota `POST /marcas`
2. **Cadastrar Modelos:** Rota `POST /modelos` (vinculando ao ID da Marca).
3. **Cadastrar Veículos:** Rota `POST /veiculos` (vinculando Marca e Modelo).
4. **Consulta e Filtro Avançado:** Rota `GET /veiculos/filtro`. Permite buscar carros em tempo real cruzando dados como Marca, Modelo, Ano, Status (ex: "Disponível") e Preço Máximo.
5. **Atualizar e Deletar:** Rotas `PUT` e `DELETE` gerenciadas com segurança através do `ID` único do veículo.

---
**Autor:** Flávio (VaGNaroK) / Gilberto Vagner Ferreira Cavalcante
*Projeto desenvolvido para a disciplina de Object Oriented Programming.*