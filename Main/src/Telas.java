
import java.io.Console;
import java.util.ArrayList;
import java.util.Scanner;

public class Telas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Console console = System.console();
        ArrayList<Object> users = new ArrayList<>();

        if (console == null){
            System.out.println("Abra um terminal para conseguir executar esse arquivo, não tente pela IDE");
        }
        else{
        System.out.println("==LOGIN==");
        System.out.print("Digite seu usuário:");
        String usuario = sc.nextLine();
        System.out.print("Digite sua senha:");
        char [] senha = console.readPassword();

        System.out.println(senha);
}
    }
}
