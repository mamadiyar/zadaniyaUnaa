public class Unaa {
    public static void main(String[] args) {
        Service servis = new Service();

        Car c1 = new ElectricCar("Tesla", "Model S", 250, "elektrichestvo");
        Car c2 = new GasCar("BMW", "M5", 300, "benzin");
        Car c3 = new GasCar("Toyota", "Supra", 280, "benzin");

        servis.dobavit(c1);
        servis.dobavit(c2);
        servis.dobavit(c3);

        servis.vseMashin();
    }
}

class Car {
    String brand;
    String model;
    int speed;
    String fuel;

    Car(String brand, String model, int speed, String fuel) {
        this.brand = brand;
        this.model = model;
        this.speed = speed;
        this.fuel = fuel;
    }

    void drive() {
        System.out.println(brand + " " + model + " edet so skorostyu " + speed + " km/h");
    }

    public String toString() {
        return brand + " " + model + " " + speed + " km/h " + fuel;
    }
}

class ElectricCar extends Car {
    ElectricCar(String brand, String model, int speed, String fuel) {
        super(brand, model, speed, fuel);
    }

    @Override
    void drive() {
        System.out.println(brand + " " + model + " edet na elektrichestve so skorostyu " + speed + " km/h");
    }
}

class GasCar extends Car {
    GasCar(String brand, String model, int speed, String fuel) {
        super(brand, model, speed, fuel);
    }

    @Override
    void drive() {
        System.out.println(brand + " " + model + " ruchit so skorostyu " + speed + " km/h");
    }
}

class Service {
    Car[] cars = new Car[10];
    int count = 0;

    public void dobavit(Car car) {
        if (count < cars.length) {
            cars[count] = car;
            count++;
        }
        System.out.println("Mashina dobavlena: " + car);
    }

    public void vseMashin() {
        System.out.println("Vse mashiny v garaje:");
        if (count == 0) {
            System.out.println("Garaj pust");
        } else {
            for (int i = 0; i < count; i++) {
                System.out.println((i + 1) + ". " + cars[i]);
            }
        }
    }
}
