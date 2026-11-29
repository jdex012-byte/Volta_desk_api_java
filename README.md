# Volta Desk API

API REST para gerenciamento de equipes técnicas, motos e ocorrências de campo da Volta Desk.

## Tecnologias

- Java 25 (LTS)
- Spring Boot 4.0.10
- Spring Web MVC
- Spring Data JPA / Hibernate
- Bean Validation (Jakarta Validation)
- Banco H2 em memória
- SpringDoc OpenAPI / Swagger UI
- Maven Wrapper

## Arquitetura e estrutura

A aplicação segue uma divisão em camadas:

```text
src/main/java/com/api/volta_desk_2/demo/
├── config/        # Dados iniciais executados no perfil test
├── controllers/   # Recursos REST e mapeamento HTTP
├── dto/           # Objetos de entrada e validação
├── entities/      # Entidades JPA e enumerações
├── repositories/  # Repositórios Spring Data JPA
└── services/      # Regras de negócio e acesso aos dados
```

Pacotes principais:

- `com.api.volta_desk_2.demo.controllers` — endpoints HTTP.
- `com.api.volta_desk_2.demo.controllers.exceptions` — tratamento padronizado de erros.
- `com.api.volta_desk_2.demo.dto` — registros de entrada da API.
- `com.api.volta_desk_2.demo.entities` — modelo persistido e relacionamentos.
- `com.api.volta_desk_2.demo.entities.enums` — estados possíveis de uma ocorrência.
- `com.api.volta_desk_2.demo.repositories` — interfaces `JpaRepository`.
- `com.api.volta_desk_2.demo.services` — operações de consulta, gravação e regras de negócio.
- `com.api.volta_desk_2.demo.services.exceptions` — exceções específicas da camada de serviço.

## Modelo de domínio

### Chefe

Representa o responsável por uma equipe.

- `id`: identificador gerado automaticamente.
- `nome`: nome do chefe.
- `email`: endereço de e-mail válido.
- `telefone`: telefone.
- Relação: um chefe pode supervisionar vários funcionários.

### Funcionário

Representa o técnico que atende ocorrências.

- `id`: identificador gerado automaticamente.
- `nome`: nome do técnico.
- `matricula`: matrícula funcional.
- `especialidade`: área de atuação, por exemplo hidráulica ou elétrica.
- `chefe`: chefe associado.
- Relação: pode estar vinculado a várias ocorrências.

### Moto

Representa uma motocicleta da frota.

- `id`: identificador gerado automaticamente.
- `placa`: placa da moto.
- `modelo`: modelo ou descrição.
- `ano`: ano do veículo.
- `disponivel`: indica se a moto pode ser alocada.
- Relação: pode estar vinculada a várias ocorrências.

### Ocorrência

Representa uma demanda técnica registrada no sistema.

- `id`: identificador gerado automaticamente.
- `titulo`: título resumido.
- `descricao`: descrição detalhada.
- `localizacao`: endereço ou ponto de atendimento.
- `dataAbertura`: registrada automaticamente no instante da criação.
- `dataFechamento`: preenchida ao concluir ou cancelar; limpa nos demais estados.
- `status`: estado atual da ocorrência.
- Relação: vários funcionários e várias motos.

### Estados da ocorrência

| Status | Significado |
|---|---|
| `ABERTA` | Registro criado, aguardando atribuição |
| `ATRIBUIDA` | Pelo menos um técnico foi atribuído |
| `EM_ATENDIMENTO` | Atendimento iniciado |
| `CONCLUIDA` | Atendimento finalizado |
| `CANCELADA` | Atendimento cancelado |

O status aceita apenas os valores acima, enviados como texto no parâmetro `status`.

## Regras de negócio da frota

- Uma ocorrência criada pela API começa com status `ABERTA`.
- Ao atribuir o primeiro técnico, o status muda de `ABERTA` para `ATRIBUIDA`.
- Uma moto só pode ser vinculada a uma ocorrência quando `disponivel` é `true`.
- Ao vincular uma moto disponível, seu campo `disponivel` passa automaticamente para `false`.
- Quando a ocorrência passa para `CONCLUIDA` ou `CANCELADA`, todas as motos vinculadas são liberadas e `disponivel` passa para `true`.
- Ao alterar o status para outro valor que não seja conclusão ou cancelamento, `dataFechamento` é limpa.
- Ao concluir ou cancelar, `dataFechamento` recebe o instante da operação.
- Tentativas de vincular uma moto indisponível retornam HTTP `422 Unprocessable Entity`.
- Exclusões que violarem relacionamentos existentes retornam HTTP `400 Bad Request`.
- Registros inexistentes retornam HTTP `404 Not Found`.

## Base URL

```text
http://localhost:8080
```

Todas as requisições JSON devem usar:

```http
Content-Type: application/json
```

## Endpoints

### Chefes

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/chefes` | Lista todos os chefes |
| `GET` | `/chefes/{id}` | Busca um chefe por ID |
| `POST` | `/chefes` | Cria um chefe |
| `PUT` | `/chefes/{id}` | Atualiza um chefe |
| `DELETE` | `/chefes/{id}` | Remove um chefe |

Corpo de criação e atualização:

```json
{
  "nome": "Carlos Mendes",
  "email": "carlos@voltadesk.com",
  "telefone": "11999990001"
}
```

Validações: `nome`, `email` e `telefone` são obrigatórios; `email` deve ter formato válido.

### Funcionários

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/funcionarios` | Lista todos os funcionários |
| `GET` | `/funcionarios/{id}` | Busca um funcionário por ID |
| `POST` | `/funcionarios` | Cria um funcionário |
| `PUT` | `/funcionarios/{id}` | Atualiza um funcionário |
| `DELETE` | `/funcionarios/{id}` | Remove um funcionário |

Corpo de criação e atualização:

```json
{
  "nome": "Marcos Silva",
  "matricula": "MAT-101",
  "especialidade": "Hidraulica",
  "chefeId": 1
}
```

Validações: `nome`, `matricula`, `especialidade` e `chefeId` são obrigatórios. O `chefeId` deve existir.

### Motos

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/motos` | Lista todas as motos |
| `GET` | `/motos/disponiveis` | Lista somente motos disponíveis |
| `GET` | `/motos/{id}` | Busca uma moto por ID |
| `POST` | `/motos` | Cadastra uma moto |
| `PUT` | `/motos/{id}` | Atualiza uma moto |
| `DELETE` | `/motos/{id}` | Remove uma moto |

Corpo de criação e atualização:

```json
{
  "placa": "GIR-9A02",
  "modelo": "Honda CG 160 Titan",
  "ano": 2024,
  "disponivel": true
}
```

Validações: `placa`, `modelo` e `ano` são obrigatórios. `disponivel` é opcional no DTO, mas pode ser informado explicitamente.

### Ocorrências

| Método | Endpoint | Descrição |
|---|---|---|
| `GET` | `/ocorrencias` | Lista todas as ocorrências |
| `GET` | `/ocorrencias/{id}` | Busca uma ocorrência por ID |
| `POST` | `/ocorrencias` | Cria uma ocorrência |
| `PUT` | `/ocorrencias/{id}` | Atualiza título, descrição e localização |
| `DELETE` | `/ocorrencias/{id}` | Remove uma ocorrência |
| `POST` | `/ocorrencias/{id}/tecnicos/{funcionarioId}` | Atribui um técnico |
| `POST` | `/ocorrencias/{id}/motos/{motoId}` | Vincula uma moto disponível |
| `PATCH` | `/ocorrencias/{id}/status?status=EM_ATENDIMENTO` | Atualiza o status |

Corpo de criação e atualização:

```json
{
  "titulo": "Vazamento na rede",
  "descricao": "Rompimento de tubulacao na via principal",
  "localizacao": "Av. Industrial, 1200 - Santo Andre"
}
```

Validações: `titulo`, `descricao` e `localizacao` são obrigatórios.

Exemplo de atribuição:

```bash
curl -X POST http://localhost:8080/ocorrencias/1/tecnicos/1
curl -X POST http://localhost:8080/ocorrencias/1/motos/1
curl -X PATCH "http://localhost:8080/ocorrencias/1/status?status=EM_ATENDIMENTO"
```

Ao criar, o sistema define automaticamente `ABERTA`, `dataAbertura` e `dataFechamento` como `null`.

## Exemplo completo com cURL

```bash
# Criar ocorrência
curl -X POST http://localhost:8080/ocorrencias \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Vazamento na rede",
    "descricao": "Rompimento de tubulacao na via principal",
    "localizacao": "Av. Industrial, 1200 - Santo Andre"
  }'

# Consultar motos disponíveis
curl http://localhost:8080/motos/disponiveis

# Atribuir técnico
curl -X POST http://localhost:8080/ocorrencias/1/tecnicos/1

# Vincular moto
curl -X POST http://localhost:8080/ocorrencias/1/motos/1

# Mover para atendimento
curl -X PATCH "http://localhost:8080/ocorrencias/1/status?status=EM_ATENDIMENTO"

# Concluir ocorrência e liberar a moto
curl -X PATCH "http://localhost:8080/ocorrencias/1/status?status=CONCLUIDA"
```

Exemplo de resposta de uma ocorrência vinculada:

```json
{
  "id": 1,
  "titulo": "Vazamento na rede SABESP",
  "descricao": "Rompimento de tubulacao na via principal",
  "localizacao": "Av. Industrial, 1200 - Santo Andre",
  "dataAbertura": "2026-11-29T16:22:48Z",
  "dataFechamento": null,
  "status": "ATRIBUIDA",
  "funcionarios": [
    {
      "id": 1,
      "nome": "Marcos Silva",
      "matricula": "MAT-101",
      "especialidade": "Hidraulica",
      "chefe": {
        "id": 1,
        "nome": "Carlos Mendes",
        "email": "carlos@voltadesk.com",
        "telefone": "11999990001"
      }
    }
  ],
  "motos": [
    {
      "id": 1,
      "placa": "GIR-9A02",
      "modelo": "Honda CG 160 Titan",
      "ano": 2024,
      "disponivel": false
    }
  ]
}
```

## Dados iniciais

Com o perfil `test` ativo, a aplicação cria os seguintes registros na inicialização:

- 1 chefe:
  - Carlos Mendes, `carlos@voltadesk.com`, telefone `11999990001`.
- 2 funcionários:
  - Marcos Silva — matrícula `MAT-101`, especialidade Hidraulica.
  - Rafael Costa — matrícula `MAT-102`, especialidade Eletrica.
- 2 motos:
  - `GIR-9A02` — Honda CG 160 Titan, ano 2024, indisponível inicialmente.
  - `VLT-4B18` — Yamaha Fazer 150, ano 2023, disponível inicialmente.
- 1 ocorrência:
  - Vazamento na rede SABESP, vinculada aos dois funcionários e à moto `GIR-9A02`, com status `ATRIBUIDA`.

Os registros começam com IDs a partir de `1`, mas não devem ser considerados estáveis após reinicializações ou alterações.

## Execução

### Pré-requisitos

- JDK 25 ou superior
- Porta `8080` disponível

### Executar com Maven Wrapper

No Linux/macOS:

```bash
./mvnw spring-boot:run
```

No Windows:

```powershell
mvnw.cmd spring-boot:run
```

### Gerar e executar o JAR

```bash
./mvnw clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

No Windows, use `mvnw.cmd` no lugar de `./mvnw`.

### Testes

```bash
./mvnw test
```

## Swagger UI e OpenAPI

Com a aplicação em execução:

- Swagger UI: <http://localhost:8080/swagger-ui/index.html>
- Documentação OpenAPI JSON: <http://localhost:8080/v3/api-docs>

O Swagger permite consultar parâmetros, corpos de requisição, respostas e executar chamadas diretamente pelo navegador.

## Console H2

O banco configurado é em memória e é reiniciado a cada execução.

- Console H2: <http://localhost:8080/h2-console>
- JDBC URL: `jdbc:h2:mem:voltadeskdb`
- Usuário: `sa`
- Senha: vazia
- Driver: `org.h2.Driver`

Se o console solicitar dados de conexão, use exatamente a JDBC URL acima.

## Perfil e persistência

O arquivo `application.properties` ativa o perfil `test` por padrão:

```properties
spring.profiles.active=test
spring.jpa.hibernate.ddl-auto=create-drop
```

O H2 é criado em memória com `create-drop`, portanto dados modificados pela API são mantidos apenas enquanto o processo da aplicação estiver em execução.

## Respostas e erros

Erros comuns são retornados no formato abaixo:

```json
{
  "timestamp": "2026-11-29T16:22:48Z",
  "status": 404,
  "error": "Not Found",
  "message": "Resource not found. Id 99",
  "path": "/motos/99",
  "errors": null
}
```

Erros de validação usam HTTP `422` e incluem os campos inválidos:

```json
{
  "timestamp": "2026-11-29T16:22:48Z",
  "status": 422,
  "error": "Unprocessable Entity",
  "message": "Erro de validacao dos campos.",
  "path": "/chefes",
  "errors": [
    {
      "field": "email",
      "message": "deve ser um endereço de e-mail bem formado"
    }
  ]
}
```