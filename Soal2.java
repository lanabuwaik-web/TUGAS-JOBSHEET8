import java.util.Scanner;
public class Soal2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

         String[] cabor = {"Badminton", "Tenis Meja", "Basket", "Bola Voly"};
        for (int i = 1; i <= 5; i++) {
            System.out.println("\nData Peserta ke-" + i);
            System.out.print("Masukkan nama: ");
            String nama = in.nextLine();
            System.out.println("1. Badminton\n2. Tenis Meja\n3. Basket\n4. Bola Voly");
 
            System.out.print("Masukkan pilihan (1-4): ");
        int pilih = in.nextInt(); in.nextLine();
            if (pilih < 1 || pilih > 4) {
            System.out.println("Pilihan salah!");
            return;
        }
        

            System.out.println("\nNama: " + nama);
            System.out.println("Cabang Olahraga: " + cabor[pilih - 1]);
        }
    }
}
