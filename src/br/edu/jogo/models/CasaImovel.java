package br.edu.jogo.models;
import br.edu.jogo.game.Jogador;
import java.util.Scanner;

public class CasaImovel extends Casa {
    private double valor;
    private double aluguel;
    private Jogador dono = null;

    public CasaImovel(int posicao, String nome, double valor, double aluguel) {
        super(posicao, nome);
        this.valor = valor;
        this.aluguel = aluguel;
    }

    public double getValor() {
        return valor;
    }


    @Override
    public void executarAcao(Jogador jogador) {
        System.out.println("\n" + jogador.getNome() + " caiu em " + nome);

        Scanner sc = new Scanner(System.in);

        if (dono == null) {
            System.out.println("Preço do imóvel: R$ " + valor);
            System.out.println("Deseja comprar? (1-Sim | 2-Não)");

            String escolha = sc.nextLine().trim().toLowerCase(); // << aceita palavra ou número

            if (escolha.equals("1") || escolha.equals("sim")) {
                if (jogador.getSaldo() >= valor) {
                    dono = jogador;
                    jogador.removerSaldo(valor);
                    System.out.println(jogador.getNome() + " comprou o imóvel " + nome + "!");
                } else {
                    System.out.println("Saldo insuficiente para compra.");
                }
            } else {
                System.out.println("Jogador escolheu NÃO comprar.");
            }

        } else if (!dono.equals(jogador)) {
            jogador.removerSaldo(aluguel);
            dono.adicionarSaldo(aluguel);

            System.out.println(jogador.getNome() + " pagou aluguel de R$ "
                    + aluguel + " ao jogador " + dono.getNome());
        }
    }
}
