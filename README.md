# GameVault

Sistema de gerenciamento de catálogo e vendas de jogos digitais desenvolvido em Java com persistência em banco de dados relacional PostgreSQL via JDBC.

## Funcionalidades

* **Gestão de Catálogo:** Cadastro, consulta, atualização e exclusão (CRUD) de jogos, gêneros e desenvolvedoras.
* **Gestão de Clientes e Pedidos:** Controle de clientes, registro de pedidos e gerenciamento de itens por pedido.
* **Interface via Console:** Menu interativo em linha de comando (`Main.java`) para operação completa do sistema.

## Tecnologias Utilizadas

* **Linguagem:** Java (JDK 21)
* **Banco de Dados:** PostgreSQL
* **Conectividade:** JDBC (`postgresql-42.7.15.jar`)
* **IDE:** Eclipse

## Estrutura do Projeto

```text
GameVault/
└── gamevault/
    ├── lib/
    │   └── postgresql-42.7.15.jar    # Driver JDBC do PostgreSQL
    └── src/
        └── gamevault/
            ├── Main.java                 # Ponto de entrada e menus da aplicação
            ├── Conexao.java              # Configuração de conexão com o banco
            ├── JogoCRUD.java             # Operações CRUD de jogos
            ├── GeneroCRUD.java           # Operações CRUD de gêneros
            ├── DesenvolvedoraCRUD.java   # Operações CRUD de desenvolvedoras
            ├── ClienteCRUD.java          # Operações CRUD de clientes
            ├── PedidoCRUD.java           # Operações CRUD de pedidos
            └── ItemPedidoCRUD.java       # Operações CRUD de itens do pedido
