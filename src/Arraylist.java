import java.util.ArrayList;

public class Arraylist {

    public static void main(String[] args) {

        ArrayList<String> nombres = new ArrayList<>();

        nombres.add("Martin Cavero");
        nombres.add("Hector Gallegos");
        nombres.add("Alexander Villalon");

        System.out.println("Mis compañeros son "
                + nombres.get(0) + ", "
                + nombres.get(1) + " y "
                + nombres.get(2));
    }
}