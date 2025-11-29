package br.edu.jogo;

import br.edu.jogo.game.*;
import br.edu.jogo.models.*;
import br.edu.jogo.structures.CircularLinkedList;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        // ==============================
        //    CONFIGURA O TABULEIRO
        // ==============================
        CircularLinkedList<Casa> tabuleiro = new CircularLinkedList<>();
        tabuleiro.add(new CasaInicio(0));
        tabuleiro.add(new CasaImovel(1,"Apartamento",300,30));
        tabuleiro.add(new CasaImposto(2));
        tabuleiro.add(new CasaImovel(3,"Fazenda",500,50));
        tabuleiro.add(new CasaRestituicao(4,200)); // recebe 200 ao parar

        // ==============================
        //      CADASTRO DE JOGADORES
        // ==============================
        System.out.println("Nome do jogador 1:");
        Jogador j1 = new Jogador(sc.next(),500);

        System.out.println("Nome do jogador 2:");
        Jogador j2 = new Jogador(sc.next(),500);

        List<Jogador> jogadores = Arrays.asList(j1,j2);

        // ==============================
        //        RODADAS DO JOGO
        // ==============================
        int totalRodadas = 20; // <<< AQUI VOCÊ ALTERA O TOTAL DE RODADAS

        for (int rodada=1; rodada <= totalRodadas; rodada++) {
            System.out.println("\n============= RODADA " + rodada + " =============");

            for (Jogador j : jogadores) {

                int dado = rand.nextInt(6)+1;
                System.out.println("\n"+j.getNome()+" rolou "+dado);

                j.mover(dado, tabuleiro.size());
                Casa atual = tabuleiro.get(j.getPosicao());
                atual.executarAcao(j);

                System.out.println("Saldo atual de " + j.getNome() + ": R$ " + j.getSaldo());
            }
        }

        // ==============================
        //       FINAL DO JOGO
        // ==============================
        System.out.println("\n========================================");
        System.out.println("              FIM DO JOGO               ");
        System.out.println("========================================");

        double patrimonio1 = j1.getSaldo() + j1.valorTotalImoveis();
        double patrimonio2 = j2.getSaldo() + j2.valorTotalImoveis();

        System.out.println("\n--- RESULTADO FINAL ---");
        System.out.println(j1.getNome() + " | Saldo: R$ " + j1.getSaldo() + " | Patrimônio: R$ " + patrimonio1);
        System.out.println(j2.getNome() + " | Saldo: R$ " + j2.getSaldo() + " | Patrimônio: R$ " + patrimonio2);

        System.out.println("\n==== VENCEDOR ====");

        if (patrimonio1 > patrimonio2)
            System.out.println("🏆 " + j1.getNome() + " venceu com maior patrimônio!");
        else if (patrimonio2 > patrimonio1)
            System.out.println("🏆 " + j2.getNome() + " venceu com maior patrimônio!");
        else
            System.out.println("Empate técnico! Ambos possuem patrimônio igual! 🤝");

        System.out.println("\nObrigado por jogar! 😄");
    }
}
