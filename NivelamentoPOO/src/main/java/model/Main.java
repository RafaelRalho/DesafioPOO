package model;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Imovel> imoveis = new ArrayList<>();
        Proprietario p1 = new Proprietario("Rafael Ralho", "912345678", "11233455678");
        Proprietario p2 = new Proprietario("Joao Silva", "987654321", "99877655432");
        Apartamento apto = new Apartamento(false, "Rua Tijuca", "123", "12", true, 45, p1);
        Casa casa = new Casa(true, "Rua Carijó", "75", false, 120, p2);
        imoveis.add(apto);
        imoveis.add(casa);
        boolean running = true;

        while (running) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar Imóvel");
            System.out.println("2 - Deletar Imóvel");
            System.out.println("3 - Calcular aluguel de um imóvel");
            System.out.println("4 - Alugar imóvel");
            System.out.println("5 - Disponibilizar imóvel");
            System.out.println("6 - Listar todos os imóveis");
            System.out.println("7 - Listar imóveis alugados");
            System.out.println("8 - Listar imóveis disponíveis");
            System.out.println("9 - Contato do Proprietario");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarImovel(sc, imoveis);
                    break;
                case 2:
                    deletarImovel(sc, imoveis);
                    break;
                case 3:
                    calcularAluguel(sc, imoveis);
                    break;
                case 4:
                    alugarImovel(sc, imoveis);
                    break;
                case 5:
                    disponImovel(sc, imoveis);
                    break;
                case 6:
                    listarImoveis(imoveis);
                    break;
                case 7:
                    listarAlugados(imoveis);
                    break;
                case 8:
                    listarDisponiveis(imoveis);
                    break;
                case 9:
                    buscarContato(sc, imoveis);
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
        System.out.println("Programa finalizado.");
    }

    // metodo de cadastro
    private static void cadastrarImovel(Scanner sc, ArrayList<Imovel> imoveis) {
        int tipoOpcao;
        do {
            System.out.println("Escolha o tipo de imóvel:");
            System.out.println("1 - Casa");
            System.out.println("2 - Apartamento");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            tipoOpcao = sc.nextInt();
            sc.nextLine();
            if ( tipoOpcao == 0){
                return;
            }
            if (tipoOpcao != 1 && tipoOpcao != 2) {
                System.out.println("Opção inválida. Digite 1 ou 2.");
            }
        } while (tipoOpcao != 1 && tipoOpcao != 2);


        System.out.print("Endereço: ");
        String endereco = sc.nextLine();

        System.out.print("Número: ");
        String numero = sc.nextLine();

        String complemento = "";
        if (tipoOpcao == 2){
            System.out.print("Complemento: ");
            complemento = sc.nextLine();
        }

        System.out.print("Metragem: ");
        int metragem = sc.nextInt();
        sc.nextLine();

        String mobilia;
        boolean mobiliado = false;
        do {
            System.out.print("Mobiliado? (s/n): ");
            mobilia = sc.nextLine().trim().toLowerCase();
            if (mobilia.equals("s")) {
                mobiliado = true;
            } else if (!mobilia.equals("n")){
                System.out.println("Erro de digitação. Digite 's' ou 'n'.");
            }

        } while (!mobilia.equals("s") && !mobilia.equals("n"));

        System.out.print("Nome do proprietário: ");
        String nome = sc.nextLine();

        System.out.print("Telefone: ");
        String telefone = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        Proprietario prop = new Proprietario(nome, telefone, cpf);
        Imovel imovel;

        if (tipoOpcao == 1) {
            imovel = new Casa(false, endereco, numero, mobiliado, metragem, prop);
        } else {
            imovel = new Apartamento(false, endereco, numero, complemento, mobiliado, metragem, prop);
        }

        imoveis.add(imovel);
        System.out.println("Cadastro completo!");
    }

    // deletar imovel
    private static void deletarImovel(Scanner sc, ArrayList<Imovel> imoveis) {
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado!");
            return;
        }
        System.out.println("Escolha o índice do imóvel para deletar:");
        listarImoveis(imoveis);
        int index = sc.nextInt() - 1;
        sc.nextLine();
        if (index >= 0 && index < imoveis.size()) {
            imoveis.remove(index);
            System.out.println("Imóvel removido!");
        } else {
            System.out.println("Índice inválido!");
        }
    }

    // cálculo do aluguel
    private static void calcularAluguel(Scanner sc, ArrayList<Imovel> imoveis) {
        int condominio = 0;
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado!");
            return;
        }
        System.out.println("Escolha o imóvel:");
        listarImoveis(imoveis);
        int index = sc.nextInt() - 1;
        System.out.print("Valor por metro: ");
        int valorMetro = sc.nextInt();
        System.out.print("Período (meses): ");
        int meses = sc.nextInt();
        sc.nextLine();
        if (imoveis.get(index) instanceof Apartamento) {
            System.out.println("Valor mensal do condomínio: ");
            condominio = sc.nextInt();
        }
        if (index >= 0 && index < imoveis.size()) {
            Imovel im = imoveis.get(index);
            double aluguelMensal = im.calcular(valorMetro, condominio);
            if (imoveis.get(index) instanceof Apartamento) {
                aluguelMensal += condominio;
            }
            double valorTotal = aluguelMensal * meses;
            if (meses > 11) {
                valorTotal *= 0.9;
            }
            System.out.printf("Valor total do aluguel: R$%.2f\n", valorTotal);
            System.out.printf("Valor mensal do aluguel: R$%.2f\n", aluguelMensal);
        } else {
            System.out.println("Índice inválido!");
        }
    }

    // alugar imovel
    private static void alugarImovel(Scanner sc, ArrayList<Imovel> imoveis) {
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado!");
            return;
        }
        System.out.println("Escolha o imóvel:");
        listarImoveis(imoveis);
        int index = sc.nextInt() - 1;
        sc.nextLine();
        if (index >= 0 && index < imoveis.size()) {
            Imovel im = imoveis.get(index);
            if (im.estaAlugado()) {
                System.out.println("Este imóvel já está alugado");
            } else {
                im.setAlugado(true);
                System.out.println("Status alterado para Alugado");
            }
        } else {
            System.out.println("Índice inválido!");
        }
    }

    // disponibilizar imovel
    private static void disponImovel(Scanner sc, ArrayList<Imovel> imoveis) {
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado!");
            return;
        }
        System.out.println("Escolha o imóvel:");
        listarImoveis(imoveis);
        int index = sc.nextInt() - 1;
        sc.nextLine();
        if (index >= 0 && index < imoveis.size()) {
            Imovel im = imoveis.get(index);
            if (!im.estaAlugado()) {
                System.out.println("Este imóvel já está disponível");
            } else {
                im.setAlugado(false);
                System.out.println("Status alterado para Disponível");
            }
        } else {
            System.out.println("Índice inválido!");
        }
    }

    // listar imoveis
    private static void listarImoveis(ArrayList<Imovel> imoveis) {
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado!");
            return;
        }
        for (int i = 0; i < imoveis.size(); i++) {
            Imovel im = imoveis.get(i);
            String tipo = im instanceof Casa ? "Casa" : "Apartamento";
            String status = im.isAlugado() ? "Alugado" : "Disponível";
            System.out.println((i + 1) + " - " + tipo + ": " + im.getEndereco() + ", " + im.getNumero() + " (" + status + ")");
        }
    }

    // listar alugados
    private static void listarAlugados(ArrayList<Imovel> imoveis) {
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado!");
            return;
        }
        for (int i = 0; i < imoveis.size(); i++) {
            Imovel im = imoveis.get(i);
            if (im.estaAlugado()){
                String tipo = im instanceof Casa ? "Casa" : "Apartamento";
                String status = im.isAlugado() ? "Alugado" : "Disponível";
                System.out.println((i + 1) + " - " + tipo + ": " + im.getEndereco() + ", " + im.getNumero() + " (" + status + ")");
            }

        }
    }

    // listar disponíveis
    private static void listarDisponiveis(ArrayList<Imovel> imoveis) {
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado!");
            return;
        }
        for (int i = 0; i < imoveis.size(); i++) {
            Imovel im = imoveis.get(i);
            if (!im.estaAlugado()){
                String tipo = im instanceof Casa ? "Casa" : "Apartamento";
                String status = im.isAlugado() ? "Alugado" : "Disponível";
                System.out.println((i + 1) + " - " + tipo + ": " + im.getEndereco() + ", " + im.getNumero() + " (" + status + ")");
            }

        }
    }

    private static void buscarContato (Scanner sc, ArrayList<Imovel> imoveis) {
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imóvel cadastrado!");
            return;
        }
        System.out.println("Escolha o imóvel:");
        listarImoveis(imoveis);
        int index = sc.nextInt() - 1;
        sc.nextLine();
        if (index >= 0 && index < imoveis.size()) {
            Imovel im = imoveis.get(index);
            String contato = im.contatoProprietario();
            System.out.println(contato);
        } else {
            System.out.println("Índice inválido!");
        }
    }
}
