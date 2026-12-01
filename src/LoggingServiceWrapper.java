public class LoggingServiceWrapper implements Service {
    private Service service;

    public LoggingServiceWrapper(Service service) {
        this.service = service;
    }

    @Override
    public void addAnimal(Animal animal) {
        System.out.println("[LOG] Виклик методу addAnimal(): " + animal.getName());
        service.addAnimal(animal);
    }

    @Override
    public void removeAnimal(String animalName) {
        System.out.println("[LOG] Виклик методу removeAnimal(): " + animalName);
        service.removeAnimal(animalName);
    }

    @Override
    public void showAnimals() {
        System.out.println("[LOG] Виклик методу showAnimals()");
        service.showAnimals();
    }
}
