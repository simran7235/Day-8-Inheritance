class Person {
    String name;
    int id;
    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }
    void displayInfo() {
        System.out.println("Name: " + name + ", ID: " + id);
    }
}
interface Worker {
    void performDuties();
}
class Chef extends Person implements Worker {
    String specialty;
    Chef(String name, int id, String specialty) {
        super(name, id);
        this.specialty = specialty;
    }
    @Override
    public void performDuties() {
        System.out.println(name + " (Chef) is cooking " + specialty + " dishes.");
    }
}class Waiter extends Person implements Worker {
    int tablesAssigned;

    Waiter(String name, int id, int tablesAssigned) {
        super(name, id);
        this.tablesAssigned = tablesAssigned;
    }
    @Override
    public void performDuties() {
        System.out.println(name + " (Waiter) is serving " + tablesAssigned + " tables.");
    }
}
public class RestaurantSystem {
    public static void main(String[] args) {
        Chef chef = new Chef("Raghav", 101, "Italian");
        Waiter waiter = new Waiter("Simran", 201, 5);
        System.out.println("---- Chef Info ----");
        chef.displayInfo();
        chef.performDuties();

        System.out.println("\n---- Waiter Info ----");
        waiter.displayInfo();
        waiter.performDuties();
    }
}
