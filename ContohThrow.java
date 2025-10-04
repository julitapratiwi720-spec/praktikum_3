package praktikum_3;
public class ContohThrow {
    static void cekUmur(int umur) throws IllegalAccessException {
        if (umur < 18) {
            throw new IllegalAccessException("Akses ditolak! Umur minimal 18 tahun.");
        } else {
            System.out.println("Akses diberikan.");
        }
    }

    public static void main(String[] args) {
        try {
            cekUmur(16);
        } catch (IllegalAccessException e) {
            System.out.println("Exception tertangkap: " + e.getMessage());
        }
    }
}