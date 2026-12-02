package esdic02;

public class Clock {

    public int currentTime;

    public void displayPartOfDay() {

        if (currentTime >= 6 && currentTime <= 11) {
            System.out.println("Mattina");
        }
        else if (currentTime >= 12 && currentTime <= 17) {
            System.out.println("Pomeriggio");
        }
        else if (currentTime >= 18 && currentTime <= 22) {
            System.out.println("Sera");
        }
        else if ((currentTime >= 23 && currentTime <= 24) || (currentTime >= 0 && currentTime <= 5)) {
            System.out.println("Notte");
        }
        else {
            System.out.println("Orario inesistente");
        }
    }
}