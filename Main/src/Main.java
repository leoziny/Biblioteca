
import service.Biblioteca;
import util.Utilities;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcao = 0;


        try {
            Biblioteca.carregarJson();

            do {
                System.out.println("\n=== MENU ===");
                System.out.println("1 - Cadastrar livro");
                System.out.println("2 - Listar livros");
                System.out.println("3 - Atualizar livro");
                System.out.println("4 - Remover livro");
                System.out.println("5 - Pesquisar livro");
                System.out.println("0 - Sair");
                opcao = Utilities.lerInt(sc, "Escolha:");


                int idAtualizar = 0;
                switch (opcao) {
                    case 1:
                        System.out.print("Nome do livro: ");
                        String nome = sc.nextLine();
                        int ano = Utilities.lerInt(sc, "Ano de lançamento:");

                        Biblioteca.adicionarLivro(nome, ano);
                        Biblioteca.salvarJson();
                        break;

                    case 2:
                        Biblioteca.listarLivros();

                        break;

                    case 3:

                        Biblioteca.listarLivros();
                        while (true){
                            idAtualizar = Utilities.lerInt(sc, "ID do livro (Digite 0 para sair):");
                            if (idAtualizar == 0) {
                                break;
                            } else if (Biblioteca.idExiste(idAtualizar)) {
                                sc.nextLine();
                                System.out.print("Novo nome: ");
                                String novoNome = sc.nextLine();

                                System.out.print("Novo ano: ");
                                int novoAno = Utilities.lerInt(sc, "Novo ano:");

                                Biblioteca.atualizarLivro(idAtualizar, novoNome, novoAno);
                                Biblioteca.salvarJson();
                                break;
                            } else {
                                System.out.println("Não existe esse ID...");
                            }
                        }
                        break;


                case 4:

                        Biblioteca.listarLivros();
                        System.out.print("ID do livro: ");
                        int idRemover = Utilities.lerInt(sc, "ID do livro (Digite 0 para sair):");
                        if(idRemover == 0) {
                            continue;
                        }else{
                            Biblioteca.removerLivro(idRemover);
                            Biblioteca.salvarJson();
                        }

                    break;
                case 5:
                        System.out.println("Você gostaria de pesquisar por: ");
                        System.out.println("[1] Nome (especificamente)");
                        System.out.println("[2] Ano (Livros em gerais)");
                        int opcaoPesquisar =Utilities.lerInt(sc, "Escolha:");
                        sc.nextLine(); // limpa buffer

                        if (opcaoPesquisar == 1) {
                            System.out.print("Digite o nome que deseja pesquisar: ");
                            String nomeTemporario = sc.nextLine().toLowerCase();
                            Biblioteca.pesquisarLivros(nomeTemporario);

                        } else if (opcaoPesquisar == 2) {
                            int anoTemporario =  Utilities.lerInt(sc, "Digite o ano que deseja pesquisar os livros:");
                            sc.nextLine(); // limpa buffer
                            Biblioteca.pesquisarLivros(anoTemporario);

                        } else {
                            System.out.println("❌ Opção inválida!");
                        }
                        break;


                case 0:
                    System.out.println("👋 Saindo...");
                    break;

                default:
                    System.out.println("❌ Opção inválida!");
            }

            } while (opcao != 0);
        }catch (FileNotFoundException e) {
            System.out.println("Arquivo livros.json não encontrado.");
        }

            sc.close();
        }
}
