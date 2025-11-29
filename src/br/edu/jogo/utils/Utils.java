package br.edu.jogo.utils;

import java.util.Random;
import java.util.Scanner;

public class Utils {
    public static final Random RNG = new Random();
    public static final Scanner IN = new Scanner(System.in);

    public static int[] lancarDados() {
        int d1 = RNG.nextInt(6) + 1;
        int d2 = RNG.nextInt(6) + 1;
        return new int[]{d1, d2};
    }
}