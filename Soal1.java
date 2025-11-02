 import java.util.Scanner;
 public class Soal1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int N = in.nextInt(); // input N (nilai minimal 3)
        
        for (int i = 1; i <= N + 2; i++) {
            for (int j = 1; j <= N + 2; j++) {
                if (i == 1 || i == N + 2 || j == 1 || j == N + 2 || j == (N + 2) / 2 + 1)
                    System.out.print(N + " ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }
    
}