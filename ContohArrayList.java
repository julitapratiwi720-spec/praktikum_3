package praktikum_3;
import java.util.ArrayList;

public class ContohArrayList {
    public static void main(String[] args) {
        ArrayList<String> nama = new ArrayList<>();
        nama.add("Julita");
        nama.add("Pratiwi");
        nama.add("Centil");

        for (String n : nama) {
            System.out.println("Nama: " + n);
        }
    }
}