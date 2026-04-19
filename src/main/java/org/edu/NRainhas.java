package org.edu;

public class NRainhas {

    private int N;
    private int[] posicoes;

    public NRainhas(int N) {
        this.N = N;
        this.posicoes = new int[N];
    }

    public void resolver() {
        colocarRainha(0);
    }

    private boolean colocarRainha(int linha) {
        if (linha == N) {
            imprimirSolucao();
            return true;
        }

        for (int coluna = 0; coluna < N; coluna++) {
            if (posicaoValida(linha, coluna)) {
                posicoes[linha] = coluna;
                if (colocarRainha(linha + 1)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean posicaoValida(int linha, int coluna) {
        for (int i = 0; i < linha; i++) {
            int outraColuna = posicoes[i];

            // mesma coluna
            if (outraColuna == coluna) return false;

            // mesma diagonal
            if (Math.abs(outraColuna - coluna) == Math.abs(i - linha)) return false;
        }
        return true;
    }

    private void imprimirSolucao() {
        for (int i = 0; i < N; i++) {
            System.out.println("Linha " + i + " Coluna " + posicoes[i]);
        }
    }

    public static void main(String[] args) {
        new NRainhas(8).resolver();
    }


    /*
 T(n) = n * T(n-1) + O(n)
 T(n-1) = (n−1) * T(n−2) + O(n-1)

 T(n) = n * T(n−1) + O(n)
      = n * [(n−1) * T(n−2) + O(n−1)] + O(n)
      = n(n−1) * T(n−2) + n * O(n-1) + O(n)
      = ...
      = n! * T(0) + O(n!)
      = O(n!)

 Cada chamada itera n colunas -> n chamadas recursivas: n * T(n−1)
 available() percorre no máximo 3n células por chamada: O(n)
*/
}
