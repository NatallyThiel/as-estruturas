package br.edu.jogo.models;
import br.edu.jogo.game.Jogador;

public class CasaImposto extends Casa {

    public CasaImposto(int posicao) {
        super(posicao, "Imposto");
    }

    @Override
    public void executarAcao(Jogador jogador) {
        double imposto = jogador.getSaldo() * 0.05;
        jogador.removerSaldo(imposto);

        System.out.println(jogador.getNome() + " pagou imposto de R$ " + imposto);
    }
}
