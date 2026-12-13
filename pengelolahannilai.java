import java.util.Scanner;

public class pengelolahannilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

  
        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = input.nextInt();

      
        if (jumlahMahasiswa <= 0) {
            System.out.println("Jumlah mahasiswa harus lebih dari 0.");
            input.close();
            return;
        }

        int[] daftarNilai = new int[jumlahMahasiswa];
        int totalNilai = 0;

     
        System.out.println("\n--- Input Nilai Mahasiswa ---");
        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            daftarNilai[i] = input.nextInt();
            totalNilai += daftarNilai[i];
        }

   
        int nilaiTertinggi = daftarNilai[0];
        int nilaiTerendah = daftarNilai[0];

   
        for (int i = 1; i < jumlahMahasiswa; i++) {
            if (daftarNilai[i] > nilaiTertinggi) {
                nilaiTertinggi = daftarNilai[i];
            }
            if (daftarNilai[i] < nilaiTerendah) {
                nilaiTerendah = daftarNilai[i];
            }
        }

    
        double rataRata = (double) totalNilai / jumlahMahasiswa;

       
        System.out.println("\n=== Hasil Rekapitulasi Nilai ===");
        System.out.printf("Nilai Rata-rata : %.2f\n", rataRata);
        System.out.println("Nilai Tertinggi : " + nilaiTertinggi);
        System.out.println("Nilai Terendah  : " + nilaiTerendah);

       
        System.out.println("\n=== Daftar Nilai & Status Kelulusan ===");
        int batasLulus = 75;
        for (int i = 0; i < jumlahMahasiswa; i++) {
            String status = (daftarNilai[i] >= batasLulus) ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + " | Nilai: " + daftarNilai[i] + " | Status: " + status);
        }

        input.close();
    }
}
