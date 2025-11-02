import java.util.Scanner;

class Menu {
    private String nama;
    private int harga;
    private String kategori;

    public Menu(String nama, int harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public String getKategori() {
        return kategori;
    }
}

public class Main {
    static Menu[] menuList = {
        // 4 makanan
        new Menu("Bakmi Polos", 20000, "Makanan"),
        new Menu("Bakmi Ceker", 30000, "Makanan"),
        new Menu("Bakmi Pangsit", 35000, "Makanan"),
        new Menu("Bakmi Spesial", 50000, "Makanan"),
        // 4 minuman
        new Menu("Es Teh", 10000, "Minuman"),
        new Menu("Jus Jeruk", 10000, "Minuman"),
        new Menu("Kopi Hitam", 8000, "Minuman"),
        new Menu("Air Mineral", 3000, "Minuman")
    };

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("=== SELAMAT DATANG DI RESTORAN KAMI ===");
        tampilkanMenu();

        // Array untuk menyimpan pesanan
        String[] pesananMenu = new String[4];
        int[] jumlahPesanan = new int[4];
        int jumlahMenu = 0;

        System.out.println("\nMasukkan pesanan dengan format: Nama Menu = Jumlah");
        System.out.println("Contoh: Bakmi Polos = 2");
        System.out.println("Ketik 'selesai' untuk mengakhiri pesanan (maksimal 4 menu)");

        // Input pesanan menu pertama
        System.out.print("\nPesanan 1: ");
        String pesanan1 = input.nextLine();
        if (!pesanan1.equalsIgnoreCase("selesai")) {
            String[] parts1 = pesanan1.split("=");
            if (parts1.length != 2) {
                System.out.println("Format salah! Gunakan format: Nama Menu = Jumlah");
                input.close();
                return;
            }
            String namaMenu1 = parts1[0].trim();
            String strJumlah1 = parts1[1].trim();
            if (!isMenuValid(namaMenu1)) {
                System.out.println("Menu tidak ditemukan!");
                input.close();
                return;
            }
            try {
                int jumlah1 = Integer.parseInt(strJumlah1);
                if (jumlah1 <= 0) {
                    System.out.println("Jumlah pesanan harus lebih dari 0!");
                    input.close();
                    return;
                }
                pesananMenu[0] = namaMenu1;
                jumlahPesanan[0] = jumlah1;
                jumlahMenu = 1;

                // Input pesanan menu kedua
                System.out.print("Pesanan 2: ");
                String pesanan2 = input.nextLine();
                if (!pesanan2.equalsIgnoreCase("selesai")) {
                    String[] parts2 = pesanan2.split("=");
                    if (parts2.length != 2) {
                        System.out.println("Format salah! Gunakan format: Nama Menu = Jumlah");
                        input.close();
                        return;
                    }
                    String namaMenu2 = parts2[0].trim();
                    String strJumlah2 = parts2[1].trim();
                    if (!isMenuValid(namaMenu2)) {
                        System.out.println("Menu tidak ditemukan!");
                        input.close();
                        return;
                    }
                    try {
                        int jumlah2 = Integer.parseInt(strJumlah2);
                        if (jumlah2 <= 0) {
                            System.out.println("Jumlah pesanan harus lebih dari 0!");
                            input.close();
                            return;
                        }
                        pesananMenu[1] = namaMenu2;
                        jumlahPesanan[1] = jumlah2;
                        jumlahMenu = 2;

                        // Input pesanan menu ketiga
                        System.out.print("Pesanan 3: ");
                        String pesanan3 = input.nextLine();
                        if (!pesanan3.equalsIgnoreCase("selesai")) {
                            String[] parts3 = pesanan3.split("=");
                            if (parts3.length != 2) {
                                System.out.println("Format salah! Gunakan format: Nama Menu = Jumlah");
                                input.close();
                                return;
                            }
                            String namaMenu3 = parts3[0].trim();
                            String strJumlah3 = parts3[1].trim();
                            if (!isMenuValid(namaMenu3)) {
                                System.out.println("Menu tidak ditemukan!");
                                input.close();
                                return;
                            }
                            try {
                                int jumlah3 = Integer.parseInt(strJumlah3);
                                if (jumlah3 <= 0) {
                                    System.out.println("Jumlah pesanan harus lebih dari 0!");
                                    input.close();
                                    return;
                                }
                                pesananMenu[2] = namaMenu3;
                                jumlahPesanan[2] = jumlah3;
                                jumlahMenu = 3;

                                // Input pesanan menu keempat
                                System.out.print("Pesanan 4: ");
                                String pesanan4 = input.nextLine();
                                if (!pesanan4.equalsIgnoreCase("selesai")) {
                                    String[] parts4 = pesanan4.split("=");
                                    if (parts4.length != 2) {
                                        System.out.println("Format salah! Gunakan format: Nama Menu = Jumlah");
                                        input.close();
                                        return;
                                    }
                                    String namaMenu4 = parts4[0].trim();
                                    String strJumlah4 = parts4[1].trim();
                                    if (!isMenuValid(namaMenu4)) {
                                        System.out.println("Menu tidak ditemukan!");
                                        input.close();
                                        return;
                                    }
                                    try {
                                        int jumlah4 = Integer.parseInt(strJumlah4);
                                        if (jumlah4 <= 0) {
                                            System.out.println("Jumlah pesanan harus lebih dari 0!");
                                            input.close();
                                            return;
                                        }
                                        pesananMenu[3] = namaMenu4;
                                        jumlahPesanan[3] = jumlah4;
                                        jumlahMenu = 4;
                                    } catch (NumberFormatException e) {
                                        System.out.println("Jumlah pesanan harus berupa angka!");
                                        input.close();
                                        return;
                                    }
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Jumlah pesanan harus berupa angka!");
                                input.close();
                                return;
                            }
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Jumlah pesanan harus berupa angka!");
                        input.close();
                        return;
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Jumlah pesanan harus berupa angka!");
                input.close();
                return;
            }
        }

        if (jumlahMenu > 0) {
            // Hitung total dan cetak struk
            hitungDanCetakStruk(pesananMenu, jumlahPesanan, jumlahMenu);
        } else {
            System.out.println("Tidak ada pesanan yang dimasukkan.");
        }
        
        input.close();
    }

    // Method menampilkan daftar menu
    public static void tampilkanMenu() {
        System.out.println("\n=== DAFTAR MENU ===");
        
        System.out.println("\n--- MAKANAN ---");
        if (menuList[0].getKategori().equals("Makanan")) {
            System.out.printf("1. %s - Rp%,d\n", menuList[0].getNama(), menuList[0].getHarga());
        }
        if (menuList[1].getKategori().equals("Makanan")) {
            System.out.printf("2. %s - Rp%,d\n", menuList[1].getNama(), menuList[1].getHarga());
        }
        if (menuList[2].getKategori().equals("Makanan")) {
            System.out.printf("3. %s - Rp%,d\n", menuList[2].getNama(), menuList[2].getHarga());
        }
        if (menuList[3].getKategori().equals("Makanan")) {
            System.out.printf("4. %s - Rp%,d\n", menuList[3].getNama(), menuList[3].getHarga());
        }

        System.out.println("\n--- MINUMAN ---");
        if (menuList[4].getKategori().equals("Minuman")) {
            System.out.printf("5. %s - Rp%,d\n", menuList[4].getNama(), menuList[4].getHarga());
        }
        if (menuList[5].getKategori().equals("Minuman")) {
            System.out.printf("6. %s - Rp%,d\n", menuList[5].getNama(), menuList[5].getHarga());
        }
        if (menuList[6].getKategori().equals("Minuman")) {
            System.out.printf("7. %s - Rp%,d\n", menuList[6].getNama(), menuList[6].getHarga());
        }
        if (menuList[7].getKategori().equals("Minuman")) {
            System.out.printf("8. %s - Rp%,d\n", menuList[7].getNama(), menuList[7].getHarga());
        }
        System.out.println("\n==================");
    }

    // Method untuk validasi menu
    private static boolean isMenuValid(String nama) {
        if (nama.equalsIgnoreCase(menuList[0].getNama())) return true;
        if (nama.equalsIgnoreCase(menuList[1].getNama())) return true;
        if (nama.equalsIgnoreCase(menuList[2].getNama())) return true;
        if (nama.equalsIgnoreCase(menuList[3].getNama())) return true;
        if (nama.equalsIgnoreCase(menuList[4].getNama())) return true;
        if (nama.equalsIgnoreCase(menuList[5].getNama())) return true;
        if (nama.equalsIgnoreCase(menuList[6].getNama())) return true;
        if (nama.equalsIgnoreCase(menuList[7].getNama())) return true;
        return false;
    }

    // Method untuk mendapatkan menu berdasarkan nama
    private static Menu getMenu(String nama) {
        if (nama.equalsIgnoreCase(menuList[0].getNama())) return menuList[0];
        if (nama.equalsIgnoreCase(menuList[1].getNama())) return menuList[1];
        if (nama.equalsIgnoreCase(menuList[2].getNama())) return menuList[2];
        if (nama.equalsIgnoreCase(menuList[3].getNama())) return menuList[3];
        if (nama.equalsIgnoreCase(menuList[4].getNama())) return menuList[4];
        if (nama.equalsIgnoreCase(menuList[5].getNama())) return menuList[5];
        if (nama.equalsIgnoreCase(menuList[6].getNama())) return menuList[6];
        if (nama.equalsIgnoreCase(menuList[7].getNama())) return menuList[7];
        return null;
    }

    // Method untuk menghitung dan mencetak struk
    private static void hitungDanCetakStruk(String[] pesananMenu, int[] jumlahPesanan, int jumlahItem) {
        System.out.println("\n========= STRUK PEMBAYARAN =========");
        System.out.println("Menu yang dipesan:");
        
        double totalHarga = 0;
        boolean adaMinuman = false;
        
        // Menu pertama (pasti ada)
        Menu menu1 = getMenu(pesananMenu[0]);
        int harga1 = menu1.getHarga() * jumlahPesanan[0];
        totalHarga += harga1;
        if (menu1.getKategori().equals("Minuman")) adaMinuman = true;
        System.out.printf("%s x%d - Rp%,d\n", menu1.getNama(), jumlahPesanan[0], harga1);
        
        // Menu kedua (jika ada)
        if (jumlahItem >= 2) {
            Menu menu2 = getMenu(pesananMenu[1]);
            int harga2 = menu2.getHarga() * jumlahPesanan[1];
            totalHarga += harga2;
            if (menu2.getKategori().equals("Minuman")) adaMinuman = true;
            System.out.printf("%s x%d - Rp%,d\n", menu2.getNama(), jumlahPesanan[1], harga2);
        }
        
        // Menu ketiga (jika ada)
        if (jumlahItem >= 3) {
            Menu menu3 = getMenu(pesananMenu[2]);
            int harga3 = menu3.getHarga() * jumlahPesanan[2];
            totalHarga += harga3;
            if (menu3.getKategori().equals("Minuman")) adaMinuman = true;
            System.out.printf("%s x%d - Rp%,d\n", menu3.getNama(), jumlahPesanan[2], harga3);
        }
        
        // Menu keempat (jika ada)
        if (jumlahItem == 4) {
            Menu menu4 = getMenu(pesananMenu[3]);
            int harga4 = menu4.getHarga() * jumlahPesanan[3];
            totalHarga += harga4;
            if (menu4.getKategori().equals("Minuman")) adaMinuman = true;
            System.out.printf("%s x%d - Rp%,d\n", menu4.getNama(), jumlahPesanan[3], harga4);
        }
        
        System.out.println("\nRincian Biaya:");
        System.out.printf("Total Pesanan: Rp%,d\n", (int)totalHarga);
        
        // Hitung pajak dan biaya layanan
        double pajak = totalHarga * 0.1;
        int biayaLayanan = 20000;
        
        System.out.printf("Pajak (10%%): Rp%,d\n", (int)pajak);
        System.out.printf("Biaya Pelayanan: Rp%,d\n", biayaLayanan);
        
        // Total sebelum diskon
        double totalSebelumDiskon = totalHarga + pajak + biayaLayanan;
        System.out.printf("\nTotal Sebelum Diskon: Rp%,d\n", (int)totalSebelumDiskon);
        
        // Aplikasikan diskon dan promo
        double diskon = 0;
        
        // Cek diskon 10% untuk pembelian di atas 100.000
        if (totalHarga > 100000) {
            diskon = totalSebelumDiskon * 0.1;
            System.out.printf("Diskon 10%%: -Rp%,d\n", (int)diskon);
        }
        
        // Cek promo beli 1 gratis 1 untuk minuman
        if (totalHarga > 50000 && adaMinuman) {
            System.out.println("\nSelamat! Anda mendapat promo beli 1 gratis 1 untuk minuman!");
        }
        
        // Total akhir
        double totalAkhir = totalSebelumDiskon - diskon;
        System.out.printf("\nTotal Akhir: Rp%,d\n", (int)totalAkhir);
        System.out.println("=====================================");
        System.out.println("Terima kasih telah memesan!");
    }
}
