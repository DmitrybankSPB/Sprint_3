import java.util.HashMap;
import java.util.List;

public class AnimalFarm {

    private List<String> farmAnimals;

    public AnimalFarm(List<String> farmAnimals) {
        this.farmAnimals = farmAnimals;
    }

    public HashMap<Animal, Integer> countedAnimals() {
        HashMap<Animal, Integer> countList = new HashMap<>();
        countList.put(Animal.CAT, 0);
        countList.put(Animal.COW, 0);
        countList.put(Animal.DOG, 0);
        countList.put(Animal.HORSE, 0);
        countList.put(Animal.NOT_DEFINED, 0);

        String typeOfAnimal = farmAnimals.get(0).split(" ")[0];

        Animal key;
        try {
            key = Animal.valueOf(typeOfAnimal);
        }
        catch {
            key = Animal.NOT_DEFINED;
        }


        if (countList.containsKey(a)) {
            int counter = countList.get(a);
            counter += 1;
            countList.put(a, counter);
        }
        else {

        }

        return
    }
}
