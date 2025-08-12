package br.com.dio;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        // matriz 9x9 para representar o tabuleiro
        int[][] tabuleiro = new int[9][9]; // 0 = vazio

        // matriz booleana pra representar qaul dos numero eh fixo
        boolean[][] fixo = new boolean[9][9];

        // puzzle inicial (pode ser mudado para a cada jogo, mas pelo codigo fonte)
        int[][] inicial = {
            {5,3,0, 0,7,0, 0,0,0},
            {6,0,0, 1,9,5, 0,0,0},
            {0,9,8, 0,0,0, 0,6,0},
            {8,0,0, 0,6,0, 0,0,3},
            {4,0,0, 8,0,3, 0,0,1},
            {7,0,0, 0,2,0, 0,0,6},
            {0,6,0, 0,0,0, 2,8,0},
            {0,0,0, 4,1,9, 0,0,5},
            {0,0,0, 0,8,0, 0,7,9}
        };

        // copia puzzle inicial para tabuleiro e marca fixos
        for (int i = 0; i < 9; i++) { 
            for (int j = 0; j < 9; j++) { 
                tabuleiro[i][j] = inicial[i][j]; 
                if (inicial[i][j] != 0) { 
                    fixo[i][j] = true; 
                }
            }
        }

        boolean rodando = true;
        while (rodando) {
            System.out.println("\nMENU SUDOKU");
            System.out.println("1 - Iniciar novo jogo");
            System.out.println("2 - Colocar novo numero");
            System.out.println("3 - Remover numero");
            System.out.println("4 - Verificar jogo");
            System.out.println("5 - Verificar status");
            System.out.println("6 - Finalizar jogo");
            System.out.println("0 - Sair\n");
            System.out.print("opcao: ");

            int opcao = sc.nextInt();

            switch (opcao) {
                case 1: {
                    for (int i = 0; i < 9; i++) {
                        for (int j = 0; j < 9; j++) {
                            tabuleiro[i][j] = inicial[i][j]; // volta tudo do comeco
                            fixo[i][j] = (inicial[i][j] != 0); // bool
                        }
                    }
                    System.out.println("novo jogo iniciado!");
                    break;
                }   

                case 2: {
                    System.out.print("linha (1-9): ");
                    int linha = sc.nextInt() - 1; // converte pra indice
                    System.out.print("coluna (1-9): ");
                    int coluna = sc.nextInt() - 1;
                    System.out.print("numero (1-9): ");
                    int numero = sc.nextInt();

                    if (fixo[linha][coluna]) {
                        System.out.println("nao pode alterar numero fixo!");
                    } else if (numero < 1 || numero > 9) {
                        System.out.println("numero invalido!");
                    } else if (!validaColocacao(tabuleiro, linha, coluna, numero)) {
                        System.out.println("movimento invalido! (regra violada)");
                    } else {
                        tabuleiro[linha][coluna] = numero;
                        System.out.println("numero colocado!");
                    }
                    break;
                }

                case 3: {
                    System.out.print("linha (1-9): ");
                    int linha = sc.nextInt() - 1; // mesma ideia de converter pra indice
                    System.out.print("coluna (1-9): ");
                    int coluna = sc.nextInt() - 1;

                    if (fixo[linha][coluna]) {
                        System.out.println("nao pode remover numero fixo!");
                    } else {
                        tabuleiro[linha][coluna] = 0;
                        System.out.println("numero removido!");
                    }
                    break;
                }

                case 4: {
                    mostrarTabuleiro(tabuleiro, fixo); // funçao pra deixar o switch case mais enxugado
                }

                case 5: {
                    String status = verificaStatus(tabuleiro); // funçao pra deixar o switch case mais enxugado
                    System.out.println("status: " + status);
                    break;
                }

                case 6: {
                    if (verificaStatus(tabuleiro).equals("completo")) {
                        System.out.println("jogo finalizado com sucesso!");
                        rodando = false;
                    } else {
                        System.out.println("jogo ainda nao completo ou invalido!");
                    }
                    break;
                }

                case 0: {
                    rodando = false;
                    break;
                }

                default: System.out.println("opcao invalida!"); break;
            }
        }

        sc.close();
    }

    
    public static boolean validaColocacao(int[][] t, int lin, int col, int num) { // recebe o tabuleiro todo, a linha/coluna e o valor pra verificação
        // verifica linha
        for (int j = 0; j < 9; j++) {
            if (t[lin][j] == num) return false;
        }
        // verifica coluna
        for (int i = 0; i < 9; i++) {
            if (t[i][col] == num) return false;
        }
        // verifica bloco 3x3
        int startLin = (lin / 3) * 3;
        int startCol = (col / 3) * 3;
        for (int i = startLin; i < startLin + 3; i++) {   // exemplo: linha 1 - 1/3 = 0; 0+3 = 3. ele pega o quadrado certinho percorrendo de 1 a 3.
            for (int j = startCol; j < startCol + 3; j++) {
                if (t[i][j] == num) return false;
            }
        }
        return true;
    }

    // mostra o tabuleiro
    public static void mostrarTabuleiro(int[][] t, boolean[][] fixo) {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0) {
                System.out.println("+-------+-------+-------+");
            }
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0) System.out.print("| ");
                if (t[i][j] == 0) {
                    System.out.print(". ");
                } else {
                    System.out.print(t[i][j] + " ");
                }
            }
            System.out.println("|");
        }
        System.out.println("+-------+-------+-------+");
    }

    // verifica status do jogo
    public static String verificaStatus(int[][] t) {
        boolean vazio = false;
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int val = t[i][j];
                if (val == 0) {
                    vazio = true;
                } else {
                    // checa se e valido
                    t[i][j] = 0; // pra nao dar erro de conferencia (se deixar o proprio numero, ele pode julgar invalida a colocação pq vai comparar ele com ele msm)
                    boolean valido = validaColocacao(t, i, j, val);
                    t[i][j] = val; // devolve o valor dele depois
                    if (!valido) return "invalido";
                }
            }
        }
        if (!vazio){ 
            return "completo";
        } else {
        return "incompleto";
        }
    }
}
