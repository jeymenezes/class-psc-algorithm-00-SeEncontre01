package ListaGitHub01;

import java.util.Scanner;

public class SeEncontre {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String sala;

        System.out.println("Digite o número da sala");
        sala = scanner.next();

        if (sala.equalsIgnoreCase("219a")){
            System.out.println("Você está no caminho certo.");
        } else {
            System.out.println("Você está perdido(a), se encontre.");
        }
        scanner.close();
    }
}
