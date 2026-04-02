import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Fila fila = new Fila();

        int opcao;

        do {
            System.out.println("\n1 - Gerar senha normal");
            System.out.println("2 - Gerar senha prioritária");
            System.out.println("3 - Chamar próximo");
            System.out.println("4 - Mostrar fila");
            System.out.println("0 - Sair");

            opcao = scan.nextInt();

            switch (opcao) {
                case 1:
                    fila.gerarSenhaNormal();
                    break;

                case 2:
                    fila.gerarSenhaPrioritaria();
                    break;

                case 3:
                    fila.chamarProximo();
                    break;

                case 4:
                    fila.mostrarFila();
                    break;
            }

        } while (opcao != 0);
    }
}