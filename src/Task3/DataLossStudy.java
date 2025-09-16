package Task3;

public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        // Kasus 1: Sistem Penilaian
        System.out.println("1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss!

        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        // Kasus 2: Populasi Negara
        System.out.println("2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia; // Overflow!

        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);

        // TODO: Buat 3 skenario lagi yang mendemonstrasikan data loss:
        // 3. Konversi mata uang (rupiah ke dollar dengan presisi)
        System.out.println("3. Mata uang rupiah ke dolar:");
        double rupiah = 15000.30;
        double rata2  = 15000.00;
        double dollar = rupiah / rata2;

        System.out.println("Nilai awal (Rupiah): " + rupiah);
        System.out.println("Nilai setelah dikonversi (dollar): " + dollar);
        System.out.println("Data lost karena pembulatan : " + (dollar - Math.floor(dollar)));


        //4. Pengukuran jarak GPS
        System.out.println("4. Pengukuran Jarak GPS:");
        double longitude = 115.7258594; //Koordinat kutai barat
        double longitudeBulat = Math.floor(longitude);

        System.out.println("koordinat asli: " + longitude);
        System.out.println("koordinat setelah pembulatan: " + longitudeBulat);
        System.out.println("data loss: "+(longitude - longitudeBulat));

        //5. Perhitungan waktu dengan milidetik
        System.out.println("5. Perhitungan waktu dengan milidetik:");
        double Milidetik = 1234.567;
        int detik = (int) (Milidetik / 1000);
        double sisaMilidetik = Milidetik % 1000;

        System.out.println("Waktu Awal (Milidetik): " + Milidetik);
        System.out.println("Waktu setelah dikonversi (detik): " + detik );
        System.out.println("data loss: " + sisaMilidetik);
    }
}

