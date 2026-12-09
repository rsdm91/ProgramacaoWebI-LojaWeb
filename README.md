# Loja Web — Programação para Web I

Aluno: Renan Sales de Meira

Descrição resumida do projeto: aplicação de e-commerce desenvolvida com Java 21, Servlets, JSP e JSTL. O usuário pode entrar na loja, consultar o catálogo, adicionar produtos ao carrinho e confirmar uma compra. O PostgreSQL armazena usuários, produtos, pedidos e itens de pedido. O carrinho permanece na sessão até a confirmação da compra.

## Preparar e executar no GitHub Codespaces

### Preparar o ambiente
Instruções para a preparação do ambiente do Codespaces:

1. Abra o repositório no GitHub e selecione **Code → Codespaces**. Crie um codespace na branch do projeto ou abra um existente.
2. No terminal do codespace, acesse a raiz do projeto, onde estão `pom.xml`, `Dockerfile` e `docker-compose.yml`.
3. Compile a aplicação e inicie os serviços:

   ```bash
   docker compose up --build -d
   ```

O Docker compila o projeto com Maven, gera o arquivo WAR e inicia o Tomcat e o PostgreSQL. Na primeira inicialização de um volume vazio, o PostgreSQL executa src/main/database/schema.sql para criar as tabelas e inserir os dados de teste.

4. Confira o estado dos contêineres:

   ```bash
   docker compose ps
   ```

   O serviço db deve aparecer como healthy, e o serviço lojaweb deve estar em execução na porta 8080.
5. Na aba Ports do codespace, localize a porta 8080. Se ela não aparecer, clique em Add port e informe 8080.
6. Altere a visibilidade da porta para Public.

### Acessar a aplicação

URL pública da aplicação: utilizar a URL completa da aplicação, disponibilizada no moodle, incluindo /loja-web-sessao/ no final.

## Credenciais de teste

| Campo | Valor |
|---|---|
| Nome | Renan Sales de Meira |
| E-mail | renan.meira@estudante.ifto.edu.br |
| Senha | renan |
|---|---|
| Nome | Leonardo Sales |
| E-mail | leonardo.sales@professor.ifto.edu.br |
| Senha | leonardo |

## Endpoints principais

Os caminhos abaixo são relativos à /loja-web-sessao. Por exemplo, a página de login fica em /loja-web-sessao/login.

| Método | Caminho | Funcionalidade |
|---|---|---|
| GET | / | Exibe a página inicial, a data de inicialização e a quantidade de sessões ativas. |
| GET | /login | Exibe o formulário de login. |
| POST | /login | Consulta o usuário no PostgreSQL e autentica a sessão. |
| GET | /produtos | Lista os produtos cadastrados no PostgreSQL. |
| GET | /carrinho | Exibe os itens, as quantidades, os subtotais e o total do carrinho. |
| POST | /carrinho/itens | Adiciona uma unidade do produto indicado pelo parâmetro id. |
| DELETE | /carrinho/itens?id=2 | Remove do carrinho o item do produto indicado. |
| DELETE | /carrinho | Limpa o carrinho da sessão. |
| GET | /checkout | Exibe os dados do cliente e os itens da compra para revisão. |
| POST | /pedidos | Grava o pedido e seus itens em uma única transação JDBC. |
| GET | /pedidos | Exibe a confirmação do último pedido concluído na sessão. |
| GET | /logout | Invalida a sessão e redireciona para o login. |

O EncodingFilter configura UTF-8. Em seguida, o AutenticacaoFilter verifica o atributo usuarioLogado antes de liberar /produtos, /carrinho, /carrinho/*, /checkout e /pedidos. A página inicial, o login e os arquivos em /assets/* são públicos. A ordem dos filtros está configurada em src/main/webapp/WEB-INF/web.xml.

## Testar o fechamento de um pedido

1. Abra a aplicação e entre com as credenciais de teste. A página inicial deverá exibir o nome do usuário.
2. Acesse Produtos. Começando com o carrinho vazio, adicione duas unidades de Mouse.
3. Abra Carrinho e clique em Finalizar compra.
4. No checkout, confira o nome e o e-mail do cliente. Com os dados iniciais do projeto, a compra deverá apresentar os seguintes valores:

   | Produto | Quantidade | Preço unitário | Subtotal |
   |---|---:|---:|---:|
   | Mouse | 2 | R$ 80,00 | R$ 160,00 |

5. Confira o total de R$ 160,00 e clique em Confirmar pedido. A página de confirmação deverá mostrar o número gerado para a compra. Anote esse número para a consulta abaixo.
6. Volte ao carrinho. Ele deverá estar vazio. A aplicação limpa o atributo carrinho após o commit(). Se a gravação falhar durante a transação, o DAO executa rollback() e o carrinho permanece na sessão.

### Conferir o pedido no PostgreSQL

No terminal do codespace, abra o cliente do PostgreSQL:

docker compose exec db psql -U postgres -d web1

Dentro do psql, execute a consulta abaixo. O primeiro comando solicita o número exibido na página de confirmação:

No terminal do `psql`, consulte os pedidos gravados no banco de dados:

```sql

SELECT * FROM pedido;

SELECT * FROM pedido_item;

SELECT p.id AS pedido, u.nome AS cliente, u.email, TO_CHAR(p.data_hora AT TIME ZONE 'America/Sao_Paulo', 'DD/MM/YYYY HH24:MI:SS') AS data_hora, STRING_AGG(pr.nome || ' (qtd. ' || pi.quantidade || ')', ', ' ORDER BY pr.nome) AS itens, p.total FROM pedido p JOIN usuario u ON u.id = p.usuario_id JOIN pedido_item pi ON pi.pedido_id = p.id JOIN produto pr ON pr.id = pi.produto_id GROUP BY p.id, u.nome, u.email, p.data_hora, p.total ORDER BY p.data_hora DESC;

```

Para sair do `psql`, digite `\q`.

Para a compra do exemplo, a consulta deverá retornar o pedido com uma linha de item para Mouse, quantidade 2, preço unitário 80.00 e total 160.00.

## Conferir autenticação e sessões

- Login inválido: na tela de login, informe o e-mail de teste com uma senha incorreta. A aplicação deverá exibir a mensagem de credenciais inválidas.
- Recurso protegido: em uma janela anônima nova, acesse diretamente /loja-web-sessao/checkout. O navegador deverá redirecionar para /loja-web-sessao/login, com o CSS carregado.
- Logout: após entrar na loja, clique em Sair e digite novamente a URL de /loja-web-sessao/produtos. A aplicação deverá solicitar login.
- Sessões ativas: observe o contador no rodapé da página inicial. Abra a aplicação em uma nova sessão de navegação e atualize a primeira janela para conferir o incremento. O listener decrementa o contador quando uma sessão é invalidada ou expira. A página de login pode abrir uma nova sessão anônima após o logout.
