import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;


public class Main {

    public static void main (String[] arg) {
        List<String> farm1 = new ArrayList<>();
        farm1.add("DOG Бульдог");
        farm1.add ("CAT Мурка");
        farm1.add("CAT Васька");
        farm1.add("HORSE Буян");
        farm1.add("MOUSE Mikki");
        farm1.add("HORSE Рыжий");
        farm1.add("BIRD Птица");
        farm1.add("DOG Шарик");
        farm1.add("DOG Буян");

        AnimalFarm Farm = new AnimalFarm(farm1);

        Farm.addAnimal("Иго-го");
        Farm.toString();
        System.out.println(Farm);
    }
}
