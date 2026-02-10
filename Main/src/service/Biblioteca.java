package service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import model.Livro;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Biblioteca {

    private static ArrayList<Livro> livros = new ArrayList<>();
    private static Gson gson = new Gson();



    public static void salvarJson(){
        try(FileWriter writer = new FileWriter("livros.json")) {
            gson.toJson(livros, writer);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    public static void carregarJson() throws FileNotFoundException {
        FileReader reader = new FileReader("livros.json");
         ArrayList<Livro> lista = gson.fromJson(
                reader,
                new TypeToken<ArrayList<Livro>>() {}.getType()
        );
        livros.addAll(lista);
    }

    // CREATE
    public static void adicionarLivro(String nome, int ano) {
        int ultimoId = livros.get(livros.size() -1).getId();
        Livro livro = new Livro(ultimoId + 1, nome, ano);

        livros.add(livro);
        System.out.println("✅ model.Livro cadastrado com sucesso!");
    }
    public static void pesquisarLivros(String nome){
        boolean naoExisteLivro = true;
        for (Livro l : livros){
            if(l.getNome().toLowerCase().contains(nome)){
                System.out.println("|ID " + l.getId()
                        + "| Nome " + l.getNome() +
                        "| Ano: " + l.getAno());
                naoExisteLivro = false;
            }
        }
        if (naoExisteLivro){
            System.out.println("Não existe um livro com esse nome!");
        }
    }

    public static boolean idExiste(int id){
        boolean existe = false;
        for (Livro l : Biblioteca.livros){
            if (l.getId() == id) {
                existe = true;
                break;
            }
        }
        return existe;
    }

    public static void pesquisarLivros(int ano) {
        boolean naoExisteLivro = true;

        for (Livro l : livros) {
            if (l.getAno() == ano) {
                System.out.println("|ID " + l.getId()
                        + "| Nome " + l.getNome()
                        + "| Ano: " + l.getAno());
                naoExisteLivro = false;
            }
        }

        if (naoExisteLivro) {
            System.out.println("Não existe livro com essa data de publicação.");
        }
    }

    // READ
    public static void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("📭 Nenhum livro cadastrado.");
            return;
        }


        for (Livro l : livros) {
            System.out.println(
                    "ID: " + l.getId() +
                            " | Nome: " + l.getNome() +
                            " | Ano: " + l.getAno()
            );
        }
        System.out.println("------------------------");
        System.out.println("Quantidade de Livros: " + livros.size());
        System.out.println("------------------------");
    }

    // UPDATE
    public static void atualizarLivro(int id, String novoNome, int novoAno) {
        for (Livro l : livros) {
            if (l.getId() == id) {
                l.setNome(novoNome);
                l.setAno(novoAno);
                System.out.println("✏️ model.Livro atualizado!");
                return;
            }
        }
        System.out.println("❌ model.Livro não encontrado.");
    }

    // DELETE
    public static void removerLivro(int id) {
        for (int i = 0; i < livros.size(); i++) {
            if (livros.get(i).getId() == id) {
                livros.remove(i);
                System.out.println("🗑️ model.Livro removido!");
                return;
            }
        }
        System.out.println("❌ model.Livro não encontrado.");
    }
}
