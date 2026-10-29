public class User implements Nameable, Displayable {
    private String name;
    private String phone;
    private String email;
    private String className = "User";

    public User(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (!name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Помилка: ім'я не може бути порожнім");
        }
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String getClassName() {
        return className;
    }

    @Override
    public void setClassName(String name) {
        this.className = name;
    }

    @Override
    public void showInfo() {
        System.out.println("Користувач: " + name);
        System.out.println("Телефон: " + phone);
        System.out.println("Email: " + email);
    }
}
