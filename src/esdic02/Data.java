package esdic02;

public class Data {

    public int giorno;

    public void mostraGiorno() {

        switch (giorno) {
            case 1:
                System.out.println("Lunedi");
                break;

            case 2:
                System.out.println("Martedi");
                break;

            case 3:
                System.out.println("Mercoledi");
                break;

            case 4:
                System.out.println("Giovedi");
                break;

            case 5:
                System.out.println("Venerdi");
                break;

            case 6:
                System.out.println("Sabato");
                break;

            case 7:
                System.out.println("Domenica");
                break;

            default:
                System.out.println("Numero non valido");
        }
    }
}