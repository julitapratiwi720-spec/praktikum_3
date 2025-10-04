package praktikum_3;
import java.util.HashMap;

public class ContohHashMap {
    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();
        map.put("2403055", "Julita");
        map.put("2403056", "Pratiwi");

        System.out.println("Nama dari NIM 2403055: " + map.get("2403055"));
    }
}