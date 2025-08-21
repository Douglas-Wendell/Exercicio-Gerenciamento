import java.util.Scanner;

public class Main {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Atendente atendente = new Atendente("João", "joao@example.com", "atend123", false, 0);
    Vendedor vendedor = new Vendedor("Carol", "carol@example.com", "vend456", false, 0);
    Gerente gerente = new Gerente("Douglas", "douglas@example.com", "admin789", true);

    Colaborador usuario = null;

    System.out.println("=== Sistema de Gerenciamento ===");
    System.out.println("Escolha seu tipo de colaborador:");
    System.out.println("1. Atendente");
    System.out.println("2. Vendedor");
    System.out.println("3. Gerente");
    System.out.print("Opção: ");
    int tipo = scanner.nextInt();
    scanner.nextLine(); // Consumir a quebra de linha (\n)

    switch (tipo) {
      case 1 -> usuario = atendente;
      case 2 -> usuario = vendedor;
      case 3 -> usuario = gerente;
      default -> {
        System.out.println("Opção inválida.");
        System.exit(0);
      }
    }

    System.out.println("Digite seu email: ");
    String email = scanner.nextLine();
    System.out.println("Digite sua senha: ");
    String senha = scanner.nextLine();

    System.out.println(usuario.login(email, senha));

    Boolean continuar = true;

    while (continuar) {
     System.out.println("\nEscolha uma ação:");
     if (usuario instanceof Atendente) {
      System.out.println("1 - Receber pagamento");
      System.out.println("2 - Fechar caixa");
     }
     if (usuario instanceof Vendedor) {
      System.out.println("3 - Realizar venda");
      System.out.println("4 - Consultar vendas");
     }
     if (usuario instanceof Gerente) {
      System.out.println("5 - Consultar vendas");
      System.out.println("6 - Gerar relatórios");
     }
     System.out.println("7 - Alterar dados");
     System.out.println("8 - Alterar senha");
     System.out.println("9 - Logout e sair");

     System.out.print("Opção: ");
     int opcao = scanner.nextInt();
     scanner.nextLine(); // Consumir a quebra de linha (\n)

      switch (opcao) {
        case 1 -> {
          if (usuario instanceof Atendente) {
            System.out.print("Valor recebido: ");
            double valor = scanner.nextDouble();
            scanner.nextLine(); // Consumir a quebra de linha (\n)
            ((Atendente) usuario).receberPagamento(valor);
            System.out.println("Pagamento recebido! Caixa atual: "  + ((Atendente) usuario).getValorEmCaixa());
          } else {
            System.out.println("Ação não permitida para este tipo de colaborador.");
          }
        }
        case 2 -> {
          if (usuario instanceof Atendente) {
            ((Atendente) usuario).fecharCaixa();
            System.out.println("Caixa fechado! Valor total: " + ((Atendente) usuario).getValorEmCaixa());
          } else {
            System.out.println("Ação não permitida para este tipo de colaborador.");
          }
        }
        case 3 -> {
          if (usuario instanceof Vendedor) {
            System.out.println("Venda realizada! Total de vendas: " + ((Vendedor) usuario).getQuantidadeVendas());
          } else {
            System.out.println("Ação não permitida para este tipo de colaborador.");
          }
        }
        case 4 -> {
          if (usuario instanceof Vendedor) {
            System.out.println(((Vendedor) usuario).consultarVendas());
          } else {
            System.out.println("Ação não permitida para este tipo de colaborador.");
          }
        }
        case 5 -> {
          if (usuario instanceof Gerente) {
            System.out.println(((Gerente) usuario).consultarVendas());
          } else {
            System.out.println("Ação não permitida para este tipo de colaborador.");
          }
        }
        case 6 -> {
          if (usuario instanceof Gerente) {
            ((Gerente) usuario).gerarRelatorio();
          } else {
            System.out.println("Ação não permitida para este tipo de colaborador.");
          }
        }
        case 7 -> {
          System.out.println("Digite o novo nome: ");
          String novoNome = scanner.nextLine();
          System.out.println("Digite o novo email: ");
          String novoEmail = scanner.nextLine();
          boolean novoAdmin = usuario.isAdmin();
          if (usuario instanceof Gerente) {
            System.out.print("Alterar permissão admin? (true/false): ");
            novoAdmin = scanner.nextBoolean();
            scanner.nextLine(); // Consumir a quebra de linha (\n)
          }
          System.out.println("Nome: " + novoNome + ", Email: " + novoEmail + ", Admin: " + novoAdmin);
        }
        case 8 -> {
          System.out.println("Senha antiga: ");
          String senhaAntiga = scanner.nextLine();
          System.out.println("Nova senha: ");
          String novaSenha = scanner.nextLine();
          System.out.println("Senha antiga: " + senhaAntiga + ", Nova senha: " + novaSenha);
        }
        case 9 -> {
          System.out.println(usuario.logout());
          continuar = false;
        }
        default -> System.out.println("Opção inválida. Tente novamente.");
      }
    }

    scanner.close();
    System.out.println("Sistema encerrado.");
  }
}
