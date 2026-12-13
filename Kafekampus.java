import java.util.Scanner;

public class Kafekampus {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] menu = {
            "Nasi Goreng", 
            "Mie Goreng", 
            "Roti Bakar", 
            "Kentang Goreng", 
            "Teh Tarik", 
            "Cappucino", 
            "Chocolate Ice"
        };
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        System.out.println("==========================================");
        System.out.println("      DAFTAR MENU KAFE KAMPUS");
        System.out.println("==========================================");
        
        for (int i = 0; i < menu.length; i++) {
            System.out.printf("%d. %-15s : Rp %d,-\n", (i + 1), menu[i], harga[i]);
        }
        System.out.println("==========================================\n");

        
        System.out.print("Masukkan nama makanan/minuman yang ingin dicari: ");
        String cariMenu = scanner.nextLine();
        
        int indeksKetemu = -1;
        
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(cariMenu)) {
                indeksKetemu = i;
                break;
            }
        }

        if (indeksKetemu != -1) {
            System.out.println("[DITEMUKAN] Menu '" + menu[indeksKetemu] + "' tersedia dengan harga: Rp " + harga[indeksKetemu] + ",-\n");
        } else {
            System.out.println("[TIDAK TERSEDIA] Maaf, menu '" + cariMenu + "' tidak tersedia di kafe kampus.\n");
        }

       
        System.out.print("Masukkan jumlah jenis item yang ingin dipesan: ");
        int jumlahPesanan = scanner.nextInt();
        scanner.nextLine(); 

        
        String[] daftarPesanan = new String[jumlahPesanan];
        int[] jumlahItemPesanan = new int[jumlahPesanan];
        int[] subtotalPesanan = new int[jumlahPesanan];
        int totalBiaya = 0;

        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.println("\nPesanan ke-" + (i + 1));
            boolean menuValid = false;
            String namaPilihan = "";
            int indexMenuDipilih = -1;

            while (!menuValid) {
                System.out.print("Masukkan nama menu yang dipilih: ");
                namaPilihan = scanner.nextLine();

                for (int j = 0; j < menu.length; j++) {
                    if (menu[j].equalsIgnoreCase(namaPilihan)) {
                        indexMenuDipilih = j;
                        menuValid = true;
                        break;
                    }
                }

                if (!menuValid) {
                    System.out.println("[PERINGATAN] Menu tidak valid! Silakan masukkan nama menu yang sesuai dengan daftar.");
                }
            }

            System.out.print("Masukkan jumlah " + menu[indexMenuDipilih] + " yang ingin dipesan: ");
            int qty = scanner.nextInt();
            scanner.nextLine(); 

            int subtotal = harga[indexMenuDipilih] * qty;

            
            daftarPesanan[i] = menu[indexMenuDipilih];
            jumlahItemPesanan[i] = qty;
            subtotalPesanan[i] = subtotal;

            totalBiaya += subtotal;
        }

        
        System.out.println("\n==========================================");
        System.out.println("            STRUK PEMESANAN");
        System.out.println("==========================================");
        System.out.printf("%-5s | %-18s | %-5s | %-12s\n", "No", "Nama Menu", "Jml", "Subtotal");
        System.out.println("------------------------------------------");
        
        for (int i = 0; i < jumlahPesanan; i++) {
            System.out.printf("%-5d | %-18s | %-5d | Rp %-9d\n", 
                (i + 1), 
                daftarPesanan[i], 
                jumlahItemPesanan[i], 
                subtotalPesanan[i]);
        }
        
        System.out.println("------------------------------------------");
        System.out.printf("TOTAL BIAYA: Rp %d,-\n", totalBiaya);
        System.out.println("==========================================");
        System.out.println("Terima kasih telah memesan di Kafe Kampus!");

        scanner.close();
    }
}
