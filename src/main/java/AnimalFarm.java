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

        for (String line: farmAnimals) {

            String typeOfAnimal = line.split(" ")[0];
            Animal key = Animal.valueOf(typeOfAnimal);

            try {
                int counter = countList.get(key);
                counter += 1;
                countList.put(key, counter);

            } catch (Exception exception) {
                System.out.println("Please correct string " + typeOfAnimal + ". Incorrect input data.");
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
            return uniqueName;
        }
    }

    public void addTypeAndNameAnimal() {

    }

    @Override
    public String toString() {
        for (String line: farmAnimals) {
            StringBuilder sb = new StringBuilder(line);
            sb.append("\n");
            return sb.toString();
        }

    }
}
