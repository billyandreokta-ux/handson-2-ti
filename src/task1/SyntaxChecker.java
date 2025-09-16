package task1;

public class SyntaxChecker {
    public static void main(String[] args) {
        // Coba identifikasi kesalahan dalam kode berikut
        int number = 10; // 2number tidak bisa karena karena untuk nama kelas harus diawali dengan huruf
        String first_name = "Budi"; //Tidak bisa menggunakan spasi untuk nama kelas dan harus ada tanda kurung dulu baru kutip 2
        int Class = 25; //Tidak boleh menggunakan keyword sintax java untuk nama kelas
        System.out.println("Hello World");
        boolean isActive = true; //Tidak boleh menggunakan spasi untuk nama kelas
        double nilaiRata = 85.5; //Tidak boleh menggunakan spasi untuk nama kelas
    }
}

