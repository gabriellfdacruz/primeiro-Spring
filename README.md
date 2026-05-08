# Primeira API REST com Spring Boot

Este repositório demonstra a construção de uma API REST simples utilizando o ecossistema do Spring Boot com Java.

O projeto apresenta conceitos fundamentais do desenvolvimento backend moderno, incluindo:

* Controllers
* Services
* Configurations
* Beans
* Injeção de Dependência
* Endpoints REST
* Request Params
* Path Variables
* Request Body
* Lombok

A aplicação foi estruturada em camadas para seguir boas práticas utilizadas em projetos reais com Spring.

---

# 📂 Estrutura do Projeto

Esta dentro da src dentro da main dentro do java/com/example ao entrar nesta pasta tem os itens abaixo

## 📁 `configuration`

Camada responsável pelas configurações da aplicação.

### `HelloConfiguration.java`

Classe anotada com `@Configuration`, utilizada para registrar Beans dentro do contexto do Spring.

```java id="m8v4px"
@Configuration
public class HelloConfiguration {
```

### Bean criado:

```java id="g2q7rt"
@Bean
public String helloWorld() {
    return "Hello World!";
}
```

O método acima registra uma String como Bean gerenciado pelo Spring.

---

# 📁 `controller`

Camada responsável por receber requisições HTTP da API.

Os controllers funcionam como ponto de entrada da aplicação.

---

## `HelloWorldControler.java`

Classe anotada com:

```java id="p5w1kx"
@RestController
@RequestMapping("/hello-world")
```

Isso define:

* um controller REST
* rota base `/hello-world`

---

# 🧠 Conceitos Demonstrados no Controller

## 🔹 Injeção de Dependência

O Spring injeta automaticamente a classe `HelloWorldService`.

```java id="y7m3qt"
@Autowired
private HelloWorldService helloWorldService;
```

---

## 🔹 Endpoint GET

Endpoint responsável por retornar uma mensagem simples.

```java id="h4n9vr"
@GetMapping
public String helloWorld() {
    return helloWorldService.helloWorld("Gabriel");
}
```

### Exemplo de requisição:

```http id="r6p2wy"
GET /hello-world
```

### Resposta:

```txt id="u1x8mk"
Hello World Gabriel
```

---

## 🔹 Endpoint POST

Endpoint que demonstra:

* `@PathVariable`
* `@RequestParam`
* `@RequestBody`

```java id="t9q4ls"
@PostMapping("/{id}")
public String helloWorldPost(
        @PathVariable("id") String id,
        @RequestParam(
            value = "filter",
            defaultValue = "nenhum")
            String filter,

        @RequestBody User body) {

    return "Hello world " + filter;
}
```

---

# 📁 `domain`

Camada responsável pelos modelos de dados da aplicação.

---

## `user.java`

Classe utilizada para representar um usuário.

O projeto utiliza Lombok para reduzir código boilerplate.

```java id="k3v8pt"
@Getter
@Setter
@AllArgsConstructor
public class user {
```

### Atributos:

```java id="n5r2wx"
private String name;
private String email;
```

---

# 🧠 Lombok

O Lombok gera automaticamente:

* getters
* setters
* construtores

Sem necessidade de escrever tudo manualmente.

---

# 📁 `service`

Camada responsável pela lógica de negócio da aplicação.

---

## `HelloWorldService.java`

Classe anotada com:

```java id="f1m7qy"
@Service
```

Responsável por retornar mensagens utilizadas pelo controller.

```java id="z8p3vk"
public static String helloWorld(String name) {
    return "Hello World " + name;
}
```

---

# 🚀 Fluxo da Aplicação

```txt id="q2w6ns"
Cliente HTTP
      ↓
Controller
      ↓
Service
      ↓
Resposta HTTP
```

---

# 🌐 Endpoints da API

## 🔹 GET `/hello-world`

Retorna uma mensagem simples.

### Requisição:

```http id="x7m1tr"
GET /hello-world
```

### Resposta:

```txt id="c4v8pk"
Hello World Gabriel
```

---

## 🔹 POST `/hello-world/{id}`

Recebe:

* Path Variable
* Query Param
* JSON no corpo da requisição

### Exemplo:

```http id="l5q9mw"
POST /hello-world/1?filter=teste
```

### Body JSON:

```json id="j3n6rx"
{
  "name": "Gabriel",
  "email": "gabriel@email.com"
}
```

### Resposta:

```txt id="b8p2vy"
Hello world teste
```

---

# ⚙️ Como Executar

## 1️⃣ Clone o repositório

```bash id="m4t7qx"
git clone https://github.com/seu-usuario/first-spring-app.git
```

---

## 2️⃣ Abra o projeto

Você pode utilizar:

* IntelliJ IDEA
* VS Code
* Spring Tool Suite

---

## 3️⃣ Execute a aplicação

Via Maven:

```bash id="u6r1pk"
./mvnw spring-boot:run
```

Ou execute a classe principal do Spring Boot diretamente pela IDE.

---

# 📚 Conceitos Praticados

Este projeto demonstra na prática:

* Spring Boot
* REST API
* Controllers
* Services
* Beans
* Dependency Injection
* RequestBody
* PathVariable
* RequestParam
* Lombok
* Arquitetura em Camadas

---

# 🛠️ Tecnologias Utilizadas

* Java
* Spring Boot
* Maven
* Lombok
* REST API

---

# 🎯 Objetivo do Projeto

Este projeto foi desenvolvido para praticar os primeiros conceitos do Spring Boot e entender a estrutura básica de uma API REST em Java.

Ideal para:

* iniciantes em Spring
* estudo de backend Java
* prática de APIs REST
* projetos para GitHub e portfólio

---

# 🤝 Contribuição

Contribuições são bem-vindas!

Sugestões de melhorias, novos endpoints ou otimizações podem ser enviadas via Pull Request 🚀
