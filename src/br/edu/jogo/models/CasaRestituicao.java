package br.edu.jogo.models;
import br.edu.jogo.game.Jogador;

public class CasaRestituicao extends Casa {

    private double salario;

    public CasaRestituicao(int posicao, double salario) {
        super(posicao, "Restituição");
        this.salario = salario;
    }

    @Override
    public void executarAcao(Jogador jogador) {
        double valor = salario * 0.10;
        jogador.adicionarSaldo(valor);

        System.out.println(jogador.getNome() + " recebeu restituição de R$ " + valor);
    }
}
