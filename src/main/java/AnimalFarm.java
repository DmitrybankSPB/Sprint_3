import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class AnimalFarm {

    private List<String> farmAnimals;

    public AnimalFarm(List<String> farmAnimals) {
        this.farmAnimals = farmAnimals;
    }

    public HashMap<Animal, Integer> countedAnimals() {
        HashMap<Animal, Integer> countList = new HashMap<>();
        countList.put(Animal.COW, 0);
        countList.put(Animal.DOG, 0);
        countList.put(Animal.HORSE, 0);
        countList.put(Animal.NOT_DEFINED, 0);
        countList.put(Animal.CAT, 0);

        for (int i = 0; i < countList.size(); i++) {

            String typeOfAnimal = farmAnimals.get(i).split(" ")[0];
            Animal key = Animal.valueOf(typeOfAnimal);

            try {
                key = Animal.valueOf(typeOfAnimal);
            } catch (Exception exception) {
                System.out.println("Please correct string " + typeOfAnimal + ". Incorrect input data.");
            }

            if (countList.containsKey(key)) {
                int counter = countList.get(key);
                counter += 1;
                countList.put(key, counter);
            }
        }

        return countList;
    }

    public HashSet<String> uniqueNames() {

        HashSet<String> uniqueName = new HashSet<>();
        for (String line : farmAnimals) {
            try {
                String[] parts = line.split(" ");
                String name = parts[1];
                uniqueName.add(name);
            } catch (Exception exception) {
                System.out.println("Please correct string " + line + ". Incorrect input data");
            }
        }
    }
}
