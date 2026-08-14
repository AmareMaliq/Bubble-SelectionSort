public class SortingNama {

    public static int bandingkanNama(String nama1, String nama2) {
        int panjangTerkecil;

        if (nama1.length() < nama2.length()) {
            panjangTerkecil = nama1.length();
        } else {
            panjangTerkecil = nama2.length();
        }

        for (int i = 0; i < panjangTerkecil; i++) {
            if (nama1.charAt(i) < nama2.charAt(i)) {
                return -1;
            } else if (nama1.charAt(i) > nama2.charAt(i)) {
                return 1;
            }
        }

        if (nama1.length() < nama2.length()) {
            return -1;
        } else if (nama1.length() > nama2.length()) {
            return 1;
        }

        return 0;
    }

    // Menukar nama dan alamat agar data tetap berpasangan
    public static void tukarData(String[] nama, String[] alamat, int i, int j) {
        String tempNama = nama[i];
        nama[i] = nama[j];
        nama[j] = tempNama;

        String tempAlamat = alamat[i];
        alamat[i] = alamat[j];
        alamat[j] = tempAlamat;
    }

    // Bubble Sort
    public static void bubbleSort(String[] nama, String[] alamat) {
        int n = nama.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (bandingkanNama(nama[j], nama[j + 1]) > 0) {
                    tukarData(nama, alamat, j, j + 1);
                }
            }
        }
    }

    // Selection Sort
    public static void selectionSort(String[] nama, String[] alamat) {
        int n = nama.length;

        for (int i = 0; i < n - 1; i++) {
            int indeksTerkecil = i;

            for (int j = i + 1; j < n; j++) {
                if (bandingkanNama(nama[j], nama[indeksTerkecil]) < 0) {
                    indeksTerkecil = j;
                }
            }

            if (indeksTerkecil != i) {
                tukarData(nama, alamat, i, indeksTerkecil);
            }
        }
    }

   public static void tampilkanData(String[] nama, String[] alamat) {
    System.out.printf("%-12s %s%n", "Nama", "Alamat");

    for (int i = 0; i < nama.length; i++) {
        System.out.printf("%-12s %s%n", nama[i], alamat[i]);
    }
}

    public static void main(String[] args) {

        String[] namaBubble = {
            "Fahmi", "Romi", "Andri", "Fadillah",
            "Ruli", "Rudi", "Dendi", "Zaki"
        };

        String[] alamatBubble = {
            "Jakarta", "Solo", "Jakarta", "Banyuwangi",
            "Bandung", "Bali", "Purwokerto", "Madiun"
        };

        String[] namaSelection = {
            "Fahmi", "Romi", "Andri", "Fadillah",
            "Ruli", "Rudi", "Dendi", "Zaki"
        };

        String[] alamatSelection = {
            "Jakarta", "Solo", "Jakarta", "Banyuwangi",
            "Bandung", "Bali", "Purwokerto", "Madiun"
        };

        System.out.println("DATA AWAL");
        tampilkanData(namaBubble, alamatBubble);

        bubbleSort(namaBubble, alamatBubble);
        System.out.println("\nHASIL BUBBLE SORT");
        tampilkanData(namaBubble, alamatBubble);

        selectionSort(namaSelection, alamatSelection);
        System.out.println("\nHASIL SELECTION SORT");
        tampilkanData(namaSelection, alamatSelection);
    }
}