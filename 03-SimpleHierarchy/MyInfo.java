public class MyInfo {
    public static void main(String[] args) {

        Car myCar = new Car();
        myCar.setBrand("Toyota");
        myCar.start();
        myCar.drive();

        System.out.println();

        Airplane myPlane = new Airplane();
        myPlane.setBrand("Boeing");
        myPlane.start();
        myPlane.fly();
    }
}

class Vehicle {
    private String brand;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void start() {
        System.out.println(brand + " กำลังสตาร์ท...");
    }
}

class Car extends Vehicle {
    public void drive() {
        System.out.println(getBrand() + " กำลังขับเคลื่อนบนถนน");
    }
}

class Airplane extends Vehicle {
    public void fly() {
        System.out.println(getBrand() + " กำลังบินอยู่บนท้องฟ้า");
    }
}