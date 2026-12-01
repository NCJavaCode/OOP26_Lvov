public class Main {
    public static void main(String[] args) {
        Application application1 = Application.createApplication("Олексій", "Белла");
        Application application2 = Application.createApplication("Оксана", "Мурчик",
                "Опікунство");
        application1.showInfo();
        application2.showInfo();

        Animal animal1 = new Dog("Рекс", 4, "Вівчарка");
        Animal animal2 = new Cat("Фелікс", 2, "Рудий");
        Animal animal3 = new Rabbit("Джордж", 1, true);
        animal1.showInfo();
        animal2.showInfo();
        animal2.showRecommendations();
        animal3.showRecommendations();

        Animal animal4 = AnimalFactory.createAnimal("Кіт", "Пушок", 2, "Білий");
        Animal animal5 = AnimalFactory.createAnimal("Собака", "Ральф", 3, "Лабрадор");
        Animal animal6 = AnimalFactory.createAnimal("Кролик", "Димок", 1, "false");
        animal4.showInfo();
        animal5.showInfo();
        animal6.showInfo();

        AnimalCatalog catalog = AnimalCatalog.getInstance();
        catalog.addAnimal(animal1);
        catalog.addAnimal(animal2);
        catalog.addAnimal(animal3);
        catalog.showAnimals();

        Service loggingService = new LoggingServiceWrapper(new SimpleService());
        loggingService.addAnimal(animal4);
        loggingService.showAnimals();
        loggingService.removeAnimal("Рекс");
    }
}
