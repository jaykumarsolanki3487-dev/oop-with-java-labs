
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Matrix_multiplication {

    public static void main(String[] args) throws IOException {

        // Input lene ke liye reader banaya
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.println("Matrix Multiplication Program");

        // Pehli matrix ka size input lo
        System.out.print("Enter rows of first matrix: ");
        int r1 = Integer.parseInt(br.readLine());

        System.out.print("Enter columns of first matrix: ");
        int c1 = Integer.parseInt(br.readLine());

        // Dusri matrix ka size input lo
        System.out.print("Enter rows of second matrix: ");
        int r2 = Integer.parseInt(br.readLine());

        System.out.print("Enter columns of second matrix: ");
        int c2 = Integer.parseInt(br.readLine());

        // Check karo ki multiplication possible hai ya nahi
        if (c1 != r2) {
            System.out.println("Matrix multiplication is not possible.");
            return;
        }

        // Teen matrices banayi
        int[][] A = new int[r1][c1];
        int[][] B = new int[r2][c2];
        int[][] C = new int[r1][c2];

        // First matrix ke elements input lo
        System.out.println("Enter first matrix elements:");

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c1; j++) {
                A[i][j] = Integer.parseInt(br.readLine());
            }
        }

        // Second matrix ke elements input lo
        System.out.println("Enter second matrix elements:");

        for (int i = 0; i < r2; i++) {
            for (int j = 0; j < c2; j++) {
                B[i][j] = Integer.parseInt(br.readLine());
            }
        }

        // Matrix multiplication logic
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                C[i][j] = 0;

                for (int k = 0; k < c1; k++) {
                    C[i][j] = C[i][j] + A[i][k] * B[k][j];
                }
            }
        }

        // Result matrix print karo
        System.out.println("Resultant Matrix:");

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                System.out.print(C[i][j] + "\t");
            }
            System.out.println();
        }
    }
}


//ismai elements ko row wise jamaya gya hai