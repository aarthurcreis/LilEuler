import java.util.Random;
import java.util.Scanner;
import lombok.Getter;
import lombok.Setter;

public class LilEuler {
    Random aleatorio = new Random();
    Scanner scanner = new Scanner(System.in);
    private Jogador jogador1;
    private Jogador jogador2;

    // constructor
    public LilEuler() {
        cadastro();
        System.out.println("\nJogo iniciado!");
        loop();
        portanto();
    }

    @Getter
    @Setter
    public static class Jogador {
        private String nome;
        private int pontuacao;

        public void addPontuacao(int pontuacao) {
            this.pontuacao += pontuacao;
        }
    }

    private void cadastro() {
        jogador1 = new Jogador();
        jogador2 = new Jogador();

        System.out.println("Qual o nome do jogador 1?");
        jogador1.setNome(scanner.nextLine());

        System.out.println("Qual o nome do jogador 2?");
        jogador2.setNome(scanner.nextLine());
    }

    private boolean pergunta() {
        int num1 = aleatorio.nextInt((50 - 5) + 1), num2 = aleatorio.nextInt(51); // de 5 a 50

        System.out.print(num1 + " + " + num2 + " = ");
        int resposta = scanner.nextInt();

        if(resposta == (num1 + num2)) {
            System.out.println("Resposta certa!");
            return true;
        } else {
            System.out.println("Resposta errada!");
            return false;
        }
    }

    private void loop() {
        int qtdLoop = 2;

        for(int i = 0; i < qtdLoop; i++) {
            System.out.println("\nVez de " + jogador1.getNome());
            if(pergunta()) jogador1.addPontuacao(50);

            System.out.println("\nVez de " + jogador2.getNome());
            if(pergunta()) jogador2.addPontuacao(50);
        }
    }

    private void portanto() {
        System.out.println("\n:-----------------------------------:");
        System.out.println("Jogador " + jogador1.getNome() + ": " + jogador1.getPontuacao() + " pts");
        System.out.println("Jogador " + jogador2.getNome() + ": " + jogador2.getPontuacao() + " pts");
        System.out.println(":-----------------------------------:");
    }
}