# LeiloesTDSat - Sistema de Casa de Leilões

## Sobre o projeto
Sistema desktop para informatizar as rotinas de uma casa de leilões. O projeto controla produtos que serão leiloados, cada um com nome, valor e status ("A Venda" ou "Vendido"). Possui uma tela de cadastro e uma tela de listagem de produtos, organizadas em camadas (VIEW, DAO e DTO). A implementação está em fase inicial: a estrutura das telas e a conexão com o banco já existem, e as operações de cadastro e listagem na camada DAO serão desenvolvidas nas próximas etapas. O projeto é versionado com Git e GitHub como parte das práticas de segurança e qualidade de software.

## Tecnologias utilizadas
- Java (aplicação desktop com Swing, projeto NetBeans/Ant)
- MySQL (banco `uc11`, tabela `produtos`) com MySQL Connector/J (JDBC)
- Git e GitHub (controle de versão)

## Estrutura
- `src/cadastroVIEW.java`: tela de cadastro de produtos
- `src/listagemVIEW.java`: tela de listagem de produtos
- `src/ProdutosDAO.java`: acesso a dados dos produtos
- `src/ProdutosDTO.java`: objeto de transferência de dados
- `src/conectaDAO.java`: conexão com o banco de dados
- `lib/`: drivers JDBC do MySQL

## Como executar
1. Importe o script `uc11.sql` no MySQL (banco `uc11`, tabela `produtos`).
2. A conexão está configurada em `conectaDAO.java` para `localhost`, usuário `root`, sem senha. Ajuste se necessário.
3. Abra o projeto no NetBeans e execute.
