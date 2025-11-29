package br.edu.jogo.game;

import br.edu.jogo.models.CasaImovel;

import java.util.ArrayList;
import java.util.List;

public class Jogador {

    private String nome;
    private double saldo;
    private int posicao = 0;

    public Jogador(String nome, double saldoInicial) {
        this.nome = nome;
        this.saldo = saldoInicial;
    }

    public String getNome() { return nome; }
    public double getSaldo() { return saldo; }
    public int getPosicao() { return posicao; }

    public void adicionarSaldo(double v) { saldo += v; }
    public void removerSaldo(double v) { saldo -= v; }

    public void mover(int casas, int totalCasas) {
        int antiga = posicao;
        posicao = (posicao + casas) % totalCasas;

        if (posicao < antiga) { // passou pelo início
            receber(200);
        }
    }

    public void receber(int salarioPorVolta) {
        this.saldo += salarioPorVolta;
        System.out.println(nome + " recebeu R$"+salarioPorVolta+" por completar a volta!");
    }

    private List<CasaImovel> propriedades = new ArrayList<>();

    public double valorTotalImoveis() {
        double total = 0;
        for (CasaImovel imovel : propriedades) {
            total += imovel.getValor();
        }
        return total;
    }

}
