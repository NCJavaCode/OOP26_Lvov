public class AnimalFactory {
    public static Animal createAnimal(String animalType, String name, int age, String parameter) {
        switch (animalType.trim().toLowerCase()) {
            case "кіт":
                return new Cat(name, age, parameter);

            case "собака":
                return new Dog(name, age, parameter);

            case "кролик":
                if (!parameter.equalsIgnoreCase("true") &&
                        !parameter.equalsIgnoreCase("false")) {
                    throw new IllegalArgumentException("Вакцинація повинна мати значення true або false");
                }
                return new Rabbit(name, age, Boolean.parseBoolean(parameter));

            default:
                throw new IllegalArgumentException("Введено некоректний тип тварини: " + animalType);
        }
    }
}
