package br.edu.jogo.models;

import br.edu.jogo.game.Jogador;

public class Casa {
    protected int posicao;
    protected String nome;

    public Casa(int posicao, String nome) {
        this.posicao = posicao;
        this.nome = nome;
    }

    public int getPosicao() { return posicao; }
    public String getNome() { return nome; }

    public void executarAcao(Jogador jogador) {
        System.out.println(jogador.getNome() + " está em uma casa neutra.");
    }

    @Override
    public String toString() {
        return posicao + " - " + nome;
    }
}
