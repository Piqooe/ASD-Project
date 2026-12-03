import java.util.Scanner;

public class App {
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("PROJECT ASD - SORTING & SEARCHING");

        boolean jalan = true;
        while (jalan) {
            int[] data = menuInputData();
            if (data.length == 0) {
                System.out.println("Data kosong, silakan input ulang.\n");
                continue;
            }
            System.out.println("\nData awal (" + data.length + " elemen): " + ArrayUtil.toString(data));

            menuSorting(data);
            menuSearching(data);

            System.out.print("\nUlangi program dengan data baru? (y/n): ");
            jalan = input.nextLine().trim().equalsIgnoreCase("y");
        }
        System.out.println("Terima kasih!");
    }

    private static int[] menuInputData() {
        while (true) {
            System.out.println("\n--- Pilih Mode Input Data ---");
            System.out.println("1. Random Input");
            System.out.println("2. User Input");
            int pilihan = bacaInt("Pilihan: ");
            if (pilihan == 1)
                return inputRandom();
            if (pilihan == 2)
                return inputUser();
            System.out.println("Pilihan tidak valid.");
        }
    }

    private static int[] inputRandom() {
        int jumlah;
        do {
            jumlah = bacaInt("Masukkan jumlah data yang akan di random: ");
            if (jumlah <= 0)
                System.out.println("Jumlah harus lebih dari 0.");
        } while (jumlah <= 0);
        return ArrayUtil.generateRandom(jumlah, 1, 1000);
    }

    private static int[] inputUser() {
        System.out.println("Masukkan angka satu per satu (boleh juga dipisah koma/spasi).");
        System.out.println("Ketik 'selesai' untuk berhenti.");
        int[] data = new int[10];
        int size = 0;
        while (true) {
            System.out.print("Data ke-" + (size + 1) + ": ");
            String baris = input.nextLine().trim();
            if (baris.equalsIgnoreCase("selesai"))
                break;
            if (baris.isEmpty())
                continue;

            for (String token : baris.split("[,\\s]+")) {
                if (token.isEmpty())
                    continue;
                if (token.equalsIgnoreCase("selesai")) {
                    return potong(data, size);
                }
                try {
                    int angka = Integer.parseInt(token);
                    if (size == data.length) {
                        data = perbesar(data);
                    }
                    data[size++] = angka;
                } catch (NumberFormatException e) {
                    System.out.println("'" + token + "' bukan bilangan bulat, diabaikan.");
                }
            }
        }
        return potong(data, size);
    }

    private static int[] perbesar(int[] arr) {
        int[] baru = new int[arr.length * 2];
        for (int i = 0; i < arr.length; i++) {
            baru[i] = arr[i];
        }
        return baru;
    }

    private static int[] potong(int[] arr, int size) {
        int[] hasil = new int[size];
        for (int i = 0; i < size; i++) {
            hasil[i] = arr[i];
        }
        return hasil;
    }

    private static void menuSorting(int[] data) {
        while (true) {
            System.out.println("\n--- Pilih Algoritma Sorting ---");
            System.out.println("1. Bubble Sort");
            System.out.println("2. Quick Sort");
            int pilihan = bacaInt("Pilihan: ");

            long mulai;
            long selesai;
            switch (pilihan) {
                case 1:
                    BubbleSort bubble = new BubbleSort();
                    boolean tampilkan = false;
                    if (data.length <= 20) {
                        System.out.print("Tampilkan proses tiap pass? (y/n): ");
                        tampilkan = input.nextLine().trim().equalsIgnoreCase("y");
                    }
                    mulai = System.nanoTime();
                    bubble.sort(data, tampilkan);
                    selesai = System.nanoTime();
                    System.out.println("\nHasil Bubble Sort   : " + ArrayUtil.toString(data));
                    System.out.println("Jumlah pass         : " + bubble.getJumlahPass());
                    System.out.println("Jumlah perbandingan : " + bubble.getJumlahPerbandingan());
                    System.out.println("Jumlah pertukaran   : " + bubble.getJumlahPertukaran());
                    System.out.printf("Waktu eksekusi      : %.3f ms%n", (selesai - mulai) / 1_000_000.0);
                    return;
                case 2:
                    QuickSort quick = new QuickSort();
                    mulai = System.nanoTime();
                    quick.sort(data);
                    selesai = System.nanoTime();
                    System.out.println("\nHasil Quick Sort    : " + ArrayUtil.toString(data));
                    System.out.println("Jumlah perbandingan : " + quick.getJumlahPerbandingan());
                    System.out.println("Jumlah pertukaran   : " + quick.getJumlahPertukaran());
                    System.out.printf("Waktu eksekusi      : %.3f ms%n", (selesai - mulai) / 1_000_000.0);
                    return;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private static void menuSearching(int[] data) {
        while (true) {
            System.out.println("\n--- Pilih Algoritma Searching ---");
            System.out.println("1. Linear Search");
            System.out.println("2. Interpolation Search");
            System.out.println("0. Selesai mencari");
            int pilihan = bacaInt("Pilihan: ");
            if (pilihan == 0)
                return;

            switch (pilihan) {
                case 1:
                    // TODO (Resa): panggil implementasi Linear Search di sini
                    int target = bacaInt("Masukkan angka yang dicari: ");
                    LiniearSearch linear = new LiniearSearch();

                    long mulai = System.nanoTime();
                    int hasilIndex = linear.search(data, target);
                    long selesai = System.nanoTime();

                    if (hasilIndex != -1) {
                        System.out.println("Hasil Linear Search: Angka " + target + " ditemukan pada indeks " + hasilIndex + " (posisi ke-)" + (hasilIndex + 1));
                    } else {
                        System.out.println("Hasil Linear Search : Angka " + target + " tidak ditemukan data.");
                    }

                    System.out.println("Jumlah perbandingan : " + linear.getJumlahPerbandingan());
                    System.out.printf("Waktu eksekusi      : %.3f ms%n", (selesai - mulai) / 1_000_000.0);
                    // System.out.println("Linear Search belum diimplementasikan.");
                    break;
                case 2:
                    // TODO (Faiq): panggil implementasi Interpolation Search di sini
                      java.util.Arrays.sort(data);

                    int target = bacaInt("Masukkan angka yang dicari: ");

                    long mulai = System.nanoTime();
                    int hasil = interpolationsearch.interpolationSearch(data, target);
                    long selesai = System.nanoTime();

                    if (hasil != -1) {
                        System.out.println("Data ditemukan pada indeks: " + hasil);
                    } else {
                        System.out.println("Data tidak ditemukan.");
                    }

                    System.out.printf("Waktu eksekusi: %.3f ms%n",
                            (selesai - mulai) / 1_000_000.0);
                    break;
                                default:
                                    System.out.println("Pilihan tidak valid.");
                            }
                        }
                    }

                    private static int bacaInt(String prompt) {
                        while (true) {
                            System.out.print(prompt);
                            String baris = input.nextLine().trim();
                            try {
                                return Integer.parseInt(baris);
                            } catch (NumberFormatException e) {
                                System.out.println("Input harus berupa bilangan bulat.");
                            }
        }
    }
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private static int bacaInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String baris = input.nextLine().trim();
            try {
                return Integer.parseInt(baris);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa bilangan bulat.");
            }
        }
    }
}
