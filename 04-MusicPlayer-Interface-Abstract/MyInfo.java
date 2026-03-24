public class MyInfo {
    public static void main(String[] args) {

        CDPlayer cd = new CDPlayer();
        cd.setBrand("Sony");
        cd.connect();
        cd.info();
        cd.play();

        System.out.println();

        Smartphone phone = new Smartphone();
        phone.setBrand("Apple");
        phone.connect();
        phone.info();
        phone.play();
    }
}

interface Playable {
    void play();
}

abstract class MusicDevice {
    private String brand;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void info() {
        System.out.println("เครื่องเล่นเพลงยี่ห้อ " + brand);
    }

    public abstract void connect();
}

class CDPlayer extends MusicDevice implements Playable {

    public void connect() {
        System.out.println("เชื่อมต่อแผ่น CD...");
    }

    public void play() {
        System.out.println("กำลังเล่นเพลงจาก CD");
    }
}

class Smartphone extends MusicDevice implements Playable {

    public void connect() {
        System.out.println("เชื่อมต่อผ่าน Bluetooth...");
    }

    public void play() {
        System.out.println("กำลังเล่นเพลงจาก Spotify");
    }
}