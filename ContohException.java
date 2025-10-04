package praktikum_3;
public class ContohException {
    public static void main(String[] args) {
        try {
            int hasil = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Error: Pembagian dengan nol!");
        } finally {
            System.out.println("Blok finally selalu dieksekusi.");
        }
    }
}