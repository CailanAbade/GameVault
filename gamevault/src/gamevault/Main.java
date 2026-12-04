package gamevault;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GeneroCRUD generoCrud = new GeneroCRUD();
        DesenvolvedoraCRUD devCrud = new DesenvolvedoraCRUD();
        JogoCRUD jogoCrud = new JogoCRUD();
        ClienteCRUD clienteCrud = new ClienteCRUD();
        PedidoCRUD pedidoCrud = new PedidoCRUD();
        ItemPedidoCRUD itemCrud = new ItemPedidoCRUD();
        
        
        String opcaoPrincipal;
        do {
            System.out.println("-------GAMEVAULT-------");
            System.out.println("A) Gêneros");
            System.out.println("B) Desenvolvedoras");
            System.out.println("C) Jogos");
            System.out.println("D) Clientes");
            System.out.println("E) Pedidos");
            System.out.println("F) Itens de Pedido");
            System.out.println("G) Catálogo de jogos (View)");
            System.out.println("H) Sair");
            System.out.print("Selecione uma opção: ");
            opcaoPrincipal = sc.nextLine().trim().toUpperCase();

            switch (opcaoPrincipal) {
                case "A":
                    menuGenero(sc, generoCrud);
                    break;
                case "B":
                    menuDesenvolvedora(sc, devCrud);
                    break;
                case "C":
                    menuJogo(sc, jogoCrud);
                    break;
                case "D":
                    menuCliente(sc, clienteCrud);
                    break;
                case "E":
                    menuPedido(sc, pedidoCrud);
                    break;
                case "F":
                    menuItemPedido(sc, itemCrud);
                    break;
                case "G":
                    try {
                        jogoCrud.listarCatalogoView();
                    } catch (SQLException e) {
                        System.out.println("Erro no banco de dados: " + e.getMessage());
                    }
                    break;
                case "H":
                    System.out.println("Encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (!opcaoPrincipal.equals("H"));

        sc.close();
    }

    private static void menuGenero(Scanner sc, GeneroCRUD generoCrud) {
        String opcao;
        do {
            System.out.println("--- Menu Gêneros ---");
            System.out.println("A) Inserir gênero");
            System.out.println("B) Listar gêneros");
            System.out.println("C) Atualizar gênero");
            System.out.println("D) Excluir gênero");
            System.out.println("E) Voltar");
            System.out.print("Selecione uma opção: ");
            opcao = sc.nextLine().trim().toUpperCase();

            try {
                switch (opcao) {
                    case "A":
                        System.out.print("Informe o ID do gênero: ");
                        int idInserir = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o nome do gênero: ");
                        String nomeInserir = sc.nextLine();
                        generoCrud.inserir(idInserir, nomeInserir);
                        break;
                    case "B":
                        generoCrud.listar();
                        break;
                    case "C":
                        System.out.print("Informe o ID do gênero para atualizar: ");
                        int idAtualizar = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o novo nome do gênero: ");
                        String novoNome = sc.nextLine();
                        generoCrud.atualizar(idAtualizar, novoNome);
                        break;
                    case "D": 
                        System.out.print("Informe o ID do gênero para excluir: ");
                        int idExcluir = Integer.parseInt(sc.nextLine().trim());
                        generoCrud.excluir(idExcluir);
                        break;
                    case "E":
                        System.out.println("Voltando...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                        break;
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
            }
        } while (!opcao.equals("E"));
    }

    private static void menuDesenvolvedora(Scanner sc, DesenvolvedoraCRUD devCrud) {
        String opcao;
        do {
            System.out.println("--- Menu Desenvolvedoras ---");
            System.out.println("A) Inserir desenvolvedora");
            System.out.println("B) Listar desenvolvedoras");
            System.out.println("C) Atualizar desenvolvedora");
            System.out.println("D) Excluir desenvolvedora");
            System.out.println("E) Voltar");
            System.out.print("Selecione uma opção: ");
            opcao = sc.nextLine().trim().toUpperCase();

            try {
                switch (opcao) {
                    case "A":
                        System.out.print("Informe o ID da desenvolvedora: ");
                        int idInserir = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o nome da desenvolvedora: ");
                        String nomeInserir = sc.nextLine();
                        System.out.print("Informe o país de origem: ");
                        String paisInserir = sc.nextLine();
                        devCrud.inserir(idInserir, nomeInserir, paisInserir);
                        break;
                    case "B":
                        devCrud.listar();
                        break;
                    case "C":
                        System.out.print("Informe o ID da desenvolvedora para atualizar: ");
                        int idAtualizar = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o novo nome da desenvolvedora: ");
                        String novoNome = sc.nextLine();
                        System.out.print("Informe o novo país de origem: ");
                        String novoPais = sc.nextLine();
                        devCrud.atualizar(idAtualizar, novoNome, novoPais);
                        break;
                    case "D":
                        System.out.print("Informe o ID da desenvolvedora para excluir: ");
                        int idExcluir = Integer.parseInt(sc.nextLine().trim());
                        devCrud.excluir(idExcluir);
                        break;
                    case "E":
                        System.out.println("Voltando...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                        break;
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
            }
        } while (!opcao.equals("E"));
    }

    private static void menuJogo(Scanner sc, JogoCRUD jogoCrud) {
        String opcao;
        do {
            System.out.println("--- Menu Jogos ---");
            System.out.println("A) Inserir jogo");
            System.out.println("B) Listar jogos");
            System.out.println("C) Atualizar jogo");
            System.out.println("D) Excluir jogo");
            System.out.println("E) Listar jogos detalhadamente");
            System.out.println("F) Voltar");
            System.out.print("Selecione uma opção: ");
            opcao = sc.nextLine().trim().toUpperCase();

            try {
                switch (opcao) {
                    case "A":
                        System.out.print("Informe o ID do jogo: ");
                        int idInserir = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o ID do gênero: ");
                        int idGenero = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o ID da desenvolvedora: ");
                        int idDev = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o título do jogo: ");
                        String titulo = sc.nextLine();
                        System.out.print("Informe o preço (ex.: 199.90): ");
                        double preco = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("Informe o estoque: ");
                        int estoque = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe a plataforma: ");
                        String plataforma = sc.nextLine();
                        jogoCrud.inserir(idInserir, idGenero, idDev, titulo, preco, estoque, plataforma);
                        break;
                    case "B":
                        jogoCrud.listar();
                        break;
                    case "C":
                        System.out.print("Informe o ID do jogo para atualizar: ");
                        int idAtualizar = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o novo título: ");
                        String novoTitulo = sc.nextLine();
                        System.out.print("Informe o novo preço: ");
                        double novoPreco = Double.parseDouble(sc.nextLine().trim());
                        System.out.print("Informe o novo estoque: ");
                        int novoEstoque = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe a nova plataforma: ");
                        String novaPlataforma = sc.nextLine();
                        jogoCrud.atualizar(idAtualizar, novoTitulo, novoPreco, novoEstoque, novaPlataforma);
                        break;
                    case "D":
                        System.out.print("Informe o ID do jogo para excluir: ");
                        int idExcluir = Integer.parseInt(sc.nextLine().trim());
                        jogoCrud.excluir(idExcluir);
                        break;
                    case "E":
                    	jogoCrud.listarJogosComDetalhes();
                    	break;
                    case "F":
                    	System.out.println("Voltand...");
                    default:
                        System.out.println("Opção inválida!");
                        break;
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
            }
        } while (!opcao.equals("F"));
    }

    private static void menuCliente(Scanner sc, ClienteCRUD clienteCrud) {
        String opcao;
        do {
            System.out.println("--- Menu Clientes ---");
            System.out.println("A) Inserir cliente");
            System.out.println("B) Listar clientes");
            System.out.println("C) Atualizar cliente");
            System.out.println("D) Excluir cliente");
            System.out.println("E) Total gasto pelo cliente (Function)");
            System.out.println("F) Voltar");
            System.out.print("Selecione uma opção: ");
            opcao = sc.nextLine().trim().toUpperCase();

            try {
                switch (opcao) {
                    case "A":
                        System.out.print("Informe o ID do cliente: ");
                        int idInserir = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o nome do cliente: ");
                        String nome = sc.nextLine();
                        System.out.print("Informe o CPF (11 dígitos): ");
                        String cpf = sc.nextLine().trim();
                        System.out.print("Informe o e-mail: ");
                        String email = sc.nextLine();
                        System.out.print("Informe a cidade: ");
                        String cidade = sc.nextLine();
                        System.out.print("Informe a UF (2 letras): ");
                        String uf = sc.nextLine().trim().toUpperCase();
                        clienteCrud.inserir(idInserir, nome, cpf, email, cidade, uf);
                        break;
                    case "B":
                        clienteCrud.listar();
                        break;
                    case "C":
                        System.out.print("Informe o ID do cliente para atualizar: ");
                        int idAtualizar = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o novo nome: ");
                        String novoNome = sc.nextLine();
                        System.out.print("Informe o novo e-mail: ");
                        String novoEmail = sc.nextLine();
                        System.out.print("Informe a nova cidade: ");
                        String novaCidade = sc.nextLine();
                        System.out.print("Informe a nova UF (2 letras): ");
                        String novaUf = sc.nextLine().trim().toUpperCase();
                        clienteCrud.atualizar(idAtualizar, novoNome, novoEmail, novaCidade, novaUf);
                        break;
                    case "D":
                        System.out.print("Informe o ID do cliente para excluir: ");
                        int idExcluir = Integer.parseInt(sc.nextLine().trim());
                        clienteCrud.excluir(idExcluir);
                        break;
                    case "E":
                        System.out.print("Informe o ID do cliente: ");
                        int idCliente = Integer.parseInt(sc.nextLine().trim());
                        double totalGasto = clienteCrud.buscarTotalGastoCliente(idCliente);
                        System.out.println("Total gasto pelo cliente: " + totalGasto);
                        break;
                    case "F":
                        System.out.println("Voltando...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                        break;
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
            }
        } while (!opcao.equals("F"));
    }

    private static void menuPedido(Scanner sc, PedidoCRUD pedidoCrud) {
        String opcao;
        do {
            System.out.println("--- Menu Pedidos ---");
            System.out.println("A) Inserir pedido");
            System.out.println("B) Listar pedidos");
            System.out.println("C) Atualizar pedido");
            System.out.println("D) Excluir pedido");
            System.out.println("E) Voltar");
            System.out.print("Selecione uma opção: ");
            opcao = sc.nextLine().trim().toUpperCase();

            try {
                switch (opcao) {
                    case "A":
                        System.out.print("Informe o ID do pedido: ");
                        int idPedido = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o ID do cliente: ");
                        int idCliente = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe a data (AAAA-MM-DD): ");
                        String data = sc.nextLine().trim();
                        System.out.print("Informe o status (ex.: pago, pendente): ");
                        String status = sc.nextLine();
                        System.out.print("Informe o valor total: ");
                        double valorTotal = Double.parseDouble(sc.nextLine().trim());
                        pedidoCrud.inserir(idPedido, idCliente, data, status, valorTotal);
                        break;
                    case "B":
                        pedidoCrud.listar();
                        break;
                    case "C":
                        System.out.print("Informe o ID do pedido para atualizar: ");
                        int idAtualizar = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o novo status: ");
                        String novoStatus = sc.nextLine();
                        System.out.print("Informe o novo valor total: ");
                        double novoValor = Double.parseDouble(sc.nextLine().trim());
                        pedidoCrud.atualizar(idAtualizar, novoStatus, novoValor);
                        break;
                    case "D":
                        System.out.print("Informe o ID do pedido para excluir: ");
                        int idExcluir = Integer.parseInt(sc.nextLine().trim());
                        pedidoCrud.excluir(idExcluir);
                        break;
                    case "E":
                        System.out.println("Voltando...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                        break;
                }
            } catch (SQLException | IllegalArgumentException e) {
                System.out.println("Erro (verifique os dados, números ou data AAAA-MM-DD): " + e.getMessage());
            }
        } while (!opcao.equals("E"));
    }

    private static void menuItemPedido(Scanner sc, ItemPedidoCRUD itemCrud) {
        String opcao;
        do {
            System.out.println("--- Menu Itens de Pedido ---");
            System.out.println("A) Inserir item de pedido");
            System.out.println("B) Listar itens de pedido");
            System.out.println("C) Atualizar item de pedido");
            System.out.println("D) Excluir item de pedido");
            System.out.println("E) Voltar");
            System.out.println("F) Voltar");
            System.out.print("Selecione uma opção: ");
            opcao = sc.nextLine().trim().toUpperCase();

            try {
                switch (opcao) {
                    case "A":
                        System.out.print("Informe o ID do pedido: ");
                        int idPedido = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o ID do jogo: ");
                        int idJogo = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe a quantidade: ");
                        int qtd = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o preço da unidade: ");
                        double precoUnid = Double.parseDouble(sc.nextLine().trim());
                        itemCrud.inserir(idPedido, idJogo, qtd, precoUnid);
                        break;
                    case "B":
                        itemCrud.listar();
                        break;
                    case "C":
                        System.out.print("Informe o ID do pedido: ");
                        int idPedidoAt = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o ID do jogo: ");
                        int idJogoAt = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe a nova quantidade: ");
                        int novaQtd = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o novo preço da unidade: ");
                        double novoPreco = Double.parseDouble(sc.nextLine().trim());
                        itemCrud.atualizar(idPedidoAt, idJogoAt, novaQtd, novoPreco);
                        break;
                    case "D":
                        System.out.print("Informe o ID do pedido: ");
                        int idPedidoEx = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Informe o ID do jogo: ");
                        int idJogoEx = Integer.parseInt(sc.nextLine().trim());
                        itemCrud.excluir(idPedidoEx, idJogoEx);
                        break;
                    case "E":
                    	System.out.print("Informe o ID do pedido: ");
                    	idPedido = Integer.parseInt(sc.nextLine().trim());

                    	System.out.print("Informe o ID do jogo: ");
                    	idJogo = Integer.parseInt(sc.nextLine().trim());

                    	System.out.print("Informe a quantidade: ");
                    	int quantidade = Integer.parseInt(sc.nextLine().trim());

                    	System.out.print("Informe o preço unitário: ");
                    	double precoUnidade = Double.parseDouble(sc.nextLine().trim());

                    	itemCrud.registrarItemEBaixarEstoque(idPedido, idJogo, quantidade, precoUnidade);
                    case "F":
                        System.out.println("Voltando...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                        break;
                }
            } catch (SQLException e) {
                System.out.println("Erro no banco de dados: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
            }
        } while (!opcao.equals("F"));
    }
}