import java.util.LinkedList;
import java.util.Queue;

public class Fila {

    private Queue<Senha> filaNormal = new LinkedList<>();
    private Queue<Senha> filaPrioritaria = new LinkedList<>();

    private int contadorNormal = 1;
    private int contadorPrioritario = 1;

    public void gerarSenhaNormal() {
        Senha senha = new Senha("A", contadorNormal++);
        filaNormal.add(senha);
        System.out.println("Senha gerada: " + senha.getCodigo());
    }

    public void gerarSenhaPrioritaria() {
        Senha senha = new Senha("P", contadorPrioritario++);
        filaPrioritaria.add(senha);
        System.out.println("Senha gerada: " + senha.getCodigo());
    }

    public void chamarProximo() {
        if (!filaPrioritaria.isEmpty()) {
            Senha senha = filaPrioritaria.poll();
            System.out.println("Chamando: " + senha.getCodigo());
        } else if (!filaNormal.isEmpty()) {
            Senha senha = filaNormal.poll();
            System.out.println("Chamando: " + senha.getCodigo());
        } else {
            System.out.println("Fila vazia!");
        }
    }

    public void mostrarFila() {
        System.out.println("\nFila Prioritária:");
        for (Senha s : filaPrioritaria) {
            System.out.println(s.getCodigo());
        }

        System.out.println("\nFila Normal:");
        for (Senha s : filaNormal) {
            System.out.println(s.getCodigo());
        }
    }


}
