import java.util.Arrays;
import java.util.LinkedList;

public class TUGAS {
    public static void main(String[] args) {
        
        //1. Buatlah sebuah deklarasi variabel dengan tipe data integer yang bernama ‘StrukturBaris’?
        int StrukturBaris = 10;
        System.out.println("soal 1 adalah integer = " + StrukturBaris);

        //2. deklarasi variabel dengan nama katabaru tipe data string yang berisi kata deklarasi tipe data string
        String katabaru = "deklarasi tipe data string";
        System.out.println("soal 2 adalah String = " + katabaru);

        //3. pendeklarasian array satu dimensi dengan nama ‘empatAngka’, tipe data integer, yang berisi angka (07, 10, 20, 23)
        int[] empatAngka = {7, 10, 20, 23};
        System.out.println("soal 3 adalah array satu dimensi = " + Arrays.toString(empatAngka));

        //4. deklarsi array dua dimensi dengan nama Angka tipe data string yang terdiri 3 baris 3 kolom yang berisi angka  (1, 3, 5, 14, 19, 20, 22, 27, 29)
        String[][] Angka = {
            {"1", "3", "5"},
            {"14", "19", "20"},
            {"22", "27", "29"}
        };
        System.out.println("soal 4 adalah array dua dimensi = " + Arrays.deepToString(Angka));

        //5. Buatlah deklarasi linked list dengan nama 'listAngka' yang memiliki list (22, 19, 44, 60, 72)
        LinkedList listAngka = new LinkedList();
        listAngka.add(22);
        listAngka.add(19);
        listAngka.add(44);
        listAngka.add(60);
        listAngka.add(72);
        System.out.println("soal 5 adaalah linked list = " + listAngka);
    }
    
}
