# Olivaras - Loja de Varinhas
Terceiro Trabalho de Projeto e Arquitetura de Sistemas.

Sistema simples de loja de varinhas: catálogo de **varinhas** (madeira, núcleo, preço em galeões, estoque) e **pedidos** feitos por bruxos.
Tecnologias: Java 17 + Spring Boot (back-end) e HTML + JavaScript (front-end).

## Visão geral

```
 Front-end (HTML/JS)  ──►  varinha-service (porta 8081, banco próprio)
        │
        └─────────────►  pedido-service  (porta 8082, banco próprio)
                                │
                                └──► chama o varinha-service (REST) para
                                     buscar a varinha e baixar o estoque
```

## Item 2.1 – Padrões no código

### MVC
| Parte | Onde está |
|---|---|
| **Model** | `model/Varinha.java` e `model/Pedido.java` |
| **View** | `frontend/index.html` e `frontend/app.js` |
| **Controller** | `controller/VarinhaController.java` e `controller/PedidoController.java` |

### Camadas (Layers)
Cada serviço é dividido em pastas (pacotes), e uma camada só chama a de baixo:

```
controller  →  service  →  repository  →  banco de dados
(recebe HTTP)  (regras)    (acessa dados)
```
- `controller`: recebe a requisição e chama o service (sem regras).
- `service`: regras de negócio (ex.: não vender sem estoque).
- `repository`: salva/busca no banco.
- `model`: as classes que viram tabelas.
- `client` (só no pedido-service): camada que conversa com o outro microservice.

### Microservices
São **dois projetos separados**: `varinha-service` e `pedido-service`.
Cada um tem seu `pom.xml`, seu `Dockerfile`, sua porta e seu banco de dados.
Eles conversam por HTTP/REST: o `pedido-service` usa `VarinhaClient.java` para chamar o `varinha-service`.

## Item 2.2 – Serviço
- **Front e Back separados**: o front-end (pasta `frontend`) chama as APIs REST por `fetch`.
- O `varinha-service` é um **web service REST** usado também pelo `pedido-service`.

| Método | URL | O que faz |
|---|---|---|
| GET | /api/varinhas | lista varinhas |
| GET | /api/varinhas/{id} | busca uma varinha |
| POST | /api/varinhas | cadastra varinha |
| DELETE | /api/varinhas/{id} | remove varinha |
| PUT | /api/varinhas/{id}/baixar/{qtd} | diminui o estoque |
| GET | /api/pedidos | lista pedidos |
| POST | /api/pedidos | cria pedido |

O `varinha-service` já inicia com 4 varinhas de exemplo (arquivo `data.sql`).

## Como rodar

### Opção 1 – Docker
```
docker compose up --build
```
Abra http://localhost:8080

### Opção 2 – Sem Docker (precisa de JDK 17 e Maven)
Abra 3 terminais:
```
cd varinha-service
mvn spring-boot:run

cd pedido-service
mvn spring-boot:run

cd frontend
python -m http.server 8080
```
Abra http://localhost:8080

> Os bancos são em memória: ao reiniciar um serviço, os dados voltam ao início.

## Item 2.3 – Deploy na nuvem

**Back-ends no Railway (2 serviços) e front-end na Vercel.**

1. Coloque o projeto no GitHub.
2. **Railway** → New Project → Deploy from GitHub → escolha o repositório.
   - Serviço **varinha**: em *Settings → Root Directory* coloque `varinha-service`. Depois *Networking → Generate Domain*.
   - Serviço **pedido**: Root Directory `pedido-service`. Em *Variables* adicione  
     `VARINHA_SERVICE_URL` = endereço do varinha-service (ex.: `https://varinha-xxxx.up.railway.app`, sem `/` no final). Gere o domínio também.
3. Edite `frontend/config.js` com os endereços do Railway:
   ```js
   const VARINHA_API = "https://varinha-xxxx.up.railway.app/api/varinhas";
   const PEDIDO_API = "https://pedido-xxxx.up.railway.app/api/pedidos";
   ```
   Faça commit e push.
4. **Vercel** → Add New Project → mesmo repositório → *Root Directory* = `frontend` → Deploy.

## Roteiro para apresentar (5 min)
1. Mostrar o desenho da visão geral.
2. **MVC**: abrir `Varinha.java` (Model), `VarinhaController.java` (Controller) e `app.js` (View).
3. **Camadas**: mostrar as pastas e seguir uma compra: `PedidoController → PedidoService → VarinhaClient / PedidoRepository`.
4. **Microservices**: dois projetos com Dockerfile e porta próprios, e o `VarinhaClient` chamando o outro.
5. **Demonstração**: comprar uma varinha e ver o estoque diminuir. Tentar comprar mais que o estoque (aparece erro).
6. Mostrar o sistema na nuvem.

## Glossário rápido
- `@Entity`: a classe vira tabela no banco.
- `@RestController`: responde requisições HTTP e devolve JSON.
- `@GetMapping / @PostMapping / @PutMapping / @DeleteMapping`: ligam o método a uma URL.
- `@Service`: classe de regras de negócio.
- `@Autowired`: o Spring entrega o objeto pronto (injeção de dependência).
- `@CrossOrigin`: libera o front-end para chamar a API (CORS).
- `JpaRepository`: o Spring gera o código de salvar/buscar/apagar.
- `RestTemplate`: chama outra API por HTTP.
