package br.edu.jogo.models;
import br.edu.jogo.game.Jogador;

public class CasaInicio extends Casa {

    public CasaInicio(int posicao) {
        super(posicao, "Início");
    }

    @Override
    public void executarAcao(Jogador jogador) {
        System.out.println(jogador.getNome() + " está na casa inicial.");
    }
}
