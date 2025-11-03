 import java.util.Scanner;
 public class sulit1 {
   
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Meminta input jumlah siswa
        System.out.print("Masukkan jumlah siswa: ");
        int jumlahSiswa = scanner.nextInt();
        
        // Array untuk menyimpan nilai-nilai siswa
        double[] nilai = new double[jumlahSiswa];
        
        // Memasukkan nilai untuk setiap siswa
        for (int i = 0; i < jumlahSiswa; i++) {
            System.out.print("Masukkan nilai siswa ke-" + (i + 1) + ": ");
            nilai[i] = scanner.nextDouble();
        }
        
        // Menghitung total nilai
        double total = 0;
        for (double n : nilai) {
            total += n;
        }
        
        // Menghitung rata-rata
        double rataRata = total / jumlahSiswa;
        
        // Mencetak rata-rata nilai
        System.out.println("Rata-rata nilai ujian Produktif RPL: " + rataRata);
        
        scanner.close();
    }
}


