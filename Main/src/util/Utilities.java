package util;

import java.util.Scanner;

public class Utilities {
    public static boolean validadorInt (String valor){
        try{
            Integer.parseInt(valor);
            return true;
        }catch (NumberFormatException e){
            return false;
        }
    }
    public static int lerInt(Scanner sc, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = sc.nextLine();
            if (validadorInt(entrada)) {
                return Integer.parseInt(entrada);
            }
            System.out.println("Digite um número válido.");
        }
    }

}
