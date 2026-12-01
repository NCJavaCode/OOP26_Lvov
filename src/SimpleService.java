public class SimpleService implements Service {
    private AnimalCatalog catalog;

    public SimpleService() {
        this.catalog = AnimalCatalog.getInstance();
    }

    @Override
    public void addAnimal(Animal animal) {
        catalog.addAnimal(animal);
    }

    @Override
    public void removeAnimal(String animalName) {
        catalog.removeAnimal(animalName);
    }

    @Override
    public void showAnimals() {
        catalog.showAnimals();
    }
}
