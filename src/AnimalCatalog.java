import java.util.ArrayList;

public class AnimalCatalog {
    private static AnimalCatalog instance;
    private ArrayList<Animal> animals;

    private AnimalCatalog() {
        this.animals = new ArrayList<>();
    }

    public static AnimalCatalog getInstance() {
        if (instance == null) {
            instance = new AnimalCatalog();
        }
        return instance;
    }

    public void addAnimal(Animal animal) {
        animals.add(animal);
        System.out.println("Успішно додано до списку");
    }

    public void removeAnimal(String name) {
        for (int i = 0; i < animals.size(); i++) {
            if (animals.get(i).getName().equalsIgnoreCase(name)) {
                animals.remove(i);
                System.out.println("Успішно видалено зі списку");
                return;
            }
        }
        System.out.println("Тварину не знайдено");
    }

    public void showAnimals() {
        System.out.println("Кількість тварин у притулку: " + animals.size());
        for (Animal currentAnimal : animals) {
            currentAnimal.showInfo();
            System.out.println();
        }
    }
}
