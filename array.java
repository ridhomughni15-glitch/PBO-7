import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        
        System.out.println("Masukkan barang: ");
        int n = input.nextInt();
        
        String[] kode = new String[n];
        String[] nama = new String[n];
        int[] harga = new int[n];
        int[] jumlah = new int[n];
        int[] bayar = new int[n];
        
        for (int i = 0; i < n; i++){
            System.out.println("Data ke- " + (i + 1));
            
            System.out.println("Masukkan kode: ");
            kode[i] = input.next();
            
            System.out.println("Masukkan jumlah beli: ");
            jumlah[i] = input.nextInt();
            
            switch (kode[i]) {
                case "a001":
                    nama[i] = "Buku";
                    harga[i] = 3000;
                    break;
                case "a002":
                    nama[i] = "Pensil";
                    harga[i] = 4000;
                    break;
                case "a003":
                    nama[i] = "Pulpen";
                    harga[i] = 5000;
                    break;
                default:
                    nama[i] = "Tidak Diketahui";
                    harga[i] = 0;
            }
            bayar[i] = jumlah[i] * harga[i];
        }
        
        System.out.println("TOKO SERBA ADA");
        System.out.println("=========================================================");
        System.out.println("No\tKode\tNama\tHarga\tJumlah\tBayar");
        System.out.println("=========================================================");
        
        int total = 0;
        
        for (int i = 0; i < n; i++) {
            System.out.println(
                (i + 1) + "\t" +
                kode[i] + "\t" +
                nama[i] + "\t" +
                harga[i] + "\t" +
                jumlah[i] + "\t" +
                bayar[i]
            );

            total += bayar[i];
        }

        System.out.println("=========================================================");
        System.out.println("Total Bayar:                             " + total);
        System.out.println("=========================================================");

        input.close();
        
    }
}
