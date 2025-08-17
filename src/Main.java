import java.util.Scanner;

public class Main {
        private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Digite a quantidade de linhas de A: ");
        int m = sc.nextInt();
        System.out.print("Digite a quantidade de colunas de A: ");
        int nA = sc.nextInt();
        System.out.print("Digite a quantidade de linhas de B: ");
        int nB = sc.nextInt();
        System.out.print("Digite a quantidade de colunas de B: ");
        int p = sc.nextInt();

        if(nA == nB){
            int matrizA[][] = new int[m][nA];
            int matrizB[][] = new int[nB][p];
            int matrizC[][] = new int[m][p];

            System.out.println("Insira os elementos de A (Uma linha por vez)");
            for(int i = 0; i < m; i++){
                for(int j = 0; j < nA; j++){
                    matrizA[i][j] = sc.nextInt();
                }
            }

            System.out.println("Insira os elementos de B (Uma linha por vez)");
            for(int i = 0; i < nB; i++){
                for(int j = 0; j < p; j++){
                    matrizB[i][j] = sc.nextInt();
                }
            }

            for(int i = 0; i < m; i++){
                for(int k = 0; k < p; k++){
                    for(int j = 0; j < nA; j++){
                        matrizC[i][k] += matrizA[i][j] * matrizB[j][k];
                    }
                }
            }
            String resultado = "";
            for(int i = 0; i < m; i++){
                if(i > 0){
                    resultado += "\n";
                }
                for(int j = 0; j < p; j++){
                    resultado += String.valueOf(matrizC[i][j]) + " ";
                }
            }
            System.out.println(resultado);

        } else{
            System.out.println("A quantidade de linhas de A é diferente da quantidade de colunas de B, logo não é possivel realizar a multiplicação");
        }
    }
}
