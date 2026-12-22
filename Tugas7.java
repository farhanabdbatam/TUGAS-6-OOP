//import class "Date" bawaan java untuk menampilkan waktu yang dihitung dari 01 januari 1970
import java.util.Date;

public class Tugas7 {
    public static void main(String[] args) {

        Date tanggal = new Date();

        long sekarang = System.currentTimeMillis();
        long[] waktuHabis = {
                10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L, 10000000000L, 100000000000L, sekarang };
        for (long i : waktuHabis) {
            tanggal.setTime(i);
            System.out.println("Waktu setelah ditambah: " + i + " ms ---> " + tanggal.toString());
        }
    }
}
