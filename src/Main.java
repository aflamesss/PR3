class Planet {
    private String name;
    private double distanceFromSun;
    private static int count = 0;

    public Planet(String name, double distance) {
        this.name = name;
        this.distanceFromSun = distance;
        count++;
    }

    public void showInfo() {
        System.out.println("Планета: " + name);
        System.out.println("Відстань до Сонця: " + distanceFromSun + " млн км");
        System.out.println("Номер відкритої планети: " + count);
        System.out.println("-------------------");
    }

    public static int getCount() {
        return count;
    }
}

public class Main {
    public static void main(String[] args) {
        Planet p1 = new Planet("Земля", 149.6);
        p1.showInfo();

        Planet p2 = new Planet("Марс", 227.9);
        p2.showInfo();

        Planet p3 = new Planet("Юпітер", 778.5);
        p3.showInfo();

        System.out.println("Загальна кількість відкритих планет: " + Planet.getCount());
    }
}