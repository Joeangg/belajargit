
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<String> tasks = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int pilihan;

        do {
            System.out.println("\n=== TASK MANAGER ===");
            System.out.println("1. Tambah tugas");
            System.out.println("2. Lihat tugas");
            System.out.println("3. Hapus tugas");
            System.out.println("4. Keluar");
            System.out.print("Pilih: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    tambahTugas();
                    break;

                case 2:
                    lihatTugas();
                    break;

                case 3:
                    hapusTugas();
                    break;

                case 4:
                    System.out.println("Program selesai.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 4);
    }

    static void tambahTugas() {
        System.out.print("Nama tugas: ");
        String tugas = input.nextLine();

        tasks.add(tugas);

        System.out.println("Tugas berhasil ditambahkan.");
    }

    static void lihatTugas() {
        System.out.println("\n=== DAFTAR TUGAS ===");

        if (tasks.isEmpty()) {
            System.out.println("Belum ada tugas.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            System.out.println((i + 1) + ". " + tasks.get(i));
        }
    }

    static void hapusTugas() {
        lihatTugas();

        if (tasks.isEmpty()) {
            return;
        }

        System.out.print("Nomor tugas yang dihapus: ");
        int nomor = input.nextInt();

        if (nomor >= 1 && nomor <= tasks.size()) {
            tasks.remove(nomor - 1);
            System.out.println("Tugas berhasil dihapus.");
        } else {
            System.out.println("Nomor tidak ditemukan.");
        }
    }
}