import java.util.Scanner;

public class Arraynilai {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] nilaiakhir = new int[10];

    for (int i = 0; i < nilaiakhir.length; i++){
        System.out.println("Masukkan  nilai mahasiswa ke-" + (i+1) + " :");
        nilaiakhir[i] = sc.nextInt();
    }

    for (int i =0; i < nilaiakhir.length; i++){
        String status = (nilaiakhir[i] > 70) ? "Lulus" : "Tidak Lulus";
        System.out.println("Mahasiswa ke-" + (i+1) + ": " + nilaiakhir[i] + " - " + status);
    }
    int lulus = 0;
    int tidakLulus = 0;

for (int i = 0; i < nilaiakhir.length; i++) {

    if (nilaiakhir[i] > 70) {
        lulus++;
    } else {
        tidakLulus++;
    }

}

System.out.println("Jumlah mahasiswa lulus: " + lulus);
System.out.println("Jumlah mahasiswa tidak lulus: " + tidakLulus);
    sc.close();
  }
}