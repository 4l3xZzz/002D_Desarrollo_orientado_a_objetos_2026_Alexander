import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        showMenu();
    }

    static void showMenu() {
        Scanner scanner = new Scanner(System.in);

        Character player_character = new Character();
        Enderman enderman = new Enderman();
        Creeper creeper = new Creeper();
        Zombie zombie = new Zombie();
        Dragon dragon = new Dragon();

        boolean flag_menu = true;

        System.out.println("****WELCOME TO THE SEVEN KINGDOMS****");

        while (flag_menu) {
            System.out.println("1.- CREATE CHARACTER");
            System.out.println("2.- VISUALIZE CHARACTER");
            System.out.println("3.- EXIT");
            System.out.println("4.- TESTEANDO COSITAS");

            System.out.println("CHOOSE AN OPTION");

            String user_option = scanner.nextLine();

            switch (user_option) {
                case "1":
                    System.out.println("What character do you wanna create?");
                    System.out.println("1. Zombie ");
                    System.out.println("2. Creeper");
                    System.out.println("3. Dragon");
                    System.out.println("4. Enderman");
                    System.out.println("5. Character");
                    String opcion = scanner.nextLine();
                    switch (opcion) {
                        case "1":
                            System.out.println("1");    
                            createZombie(zombie, scanner);                       
                            break;
                        case "2":
                            System.out.println("2");
                            createCreeper(creeper, scanner);                            
                            break;
                        case "3":
                            createDragon(dragon, scanner);                            
                            break;
                        case "4":
                            System.out.println("4");                            
                            break;
                        case "5":
                            createCharacter(player_character, scanner);                            
                            break;

                        
                    
                        default:
                            System.out.println("OPCIÓN INVALIDA");
                            break;
                    }
                    
                    break;

                case "2":
                    showstats(player_character);
                    break;

                case "3":
                    System.out.println("GRACIAS POR JUGAR, VUELVA PRONTO");
                    flag_menu = false;
                    break;

                case "4":
                    testeandocositas();
                    break;

                default:
                    System.out.println("OPCIÓN INVALIDA");
                    break;
            }
        }

        scanner.close();
    }

    static void testeandocositas(){
        System.out.println("Cositas del zombie");
        Zombie zombieee = new Zombie();
        zombieee.atacar();
    }
    static void createZombie(Zombie zombie, Scanner scanner) {

        System.out.println("CREATING Zombie");

        // NOMBRE DEL PERSONAJE
        System.out.println("Choose the name");

        zombie.validarNombre(scanner.nextLine());

        // VIDA DEL PERSONAJE
        System.out.println("INGRESE LOS PUNTOS DE VIDA");

        zombie.asignarVida(Integer.parseInt(scanner.nextLine()));

        // PUNTOS MÁGICOS
        System.out.println("INGRESE EL MANÁ");

        zombie.magic_points = Integer.parseInt(scanner.nextLine());

        // EDAD
        System.out.println("INGRESE LA EDAD:");

        zombie.validarEdad(Integer.parseInt(scanner.nextLine()));
    }

    static void createEnderman(Enderman enderman, Scanner scanner) {

        System.out.println("CREATING Enderman");

        // NOMBRE DEL PERSONAJE
        System.out.println("Choose the name");

        enderman.validarNombre(scanner.nextLine());

        // VIDA DEL PERSONAJE
        System.out.println("INGRESE LOS PUNTOS DE VIDA");

        enderman.asignarVida(Integer.parseInt(scanner.nextLine()));

        // PUNTOS MÁGICOS
        System.out.println("INGRESE EL MANÁ");

        enderman.magic_points = Integer.parseInt(scanner.nextLine());

        // EDAD
        System.out.println("INGRESE LA EDAD:");

        enderman.validarEdad(Integer.parseInt(scanner.nextLine()));
    }

    static void createDragon(Dragon dragon, Scanner scanner) {

        System.out.println("CREATING Dragon");

        // NOMBRE DEL PERSONAJE
        System.out.println("Choose the name");

        dragon.validarNombre(scanner.nextLine());

        // VIDA DEL PERSONAJE
        System.out.println("INGRESE LOS PUNTOS DE VIDA");

        dragon.asignarVida(Integer.parseInt(scanner.nextLine()));

        // PUNTOS MÁGICOS
        System.out.println("INGRESE EL MANÁ");

        dragon.magic_points = Integer.parseInt(scanner.nextLine());

        // EDAD
        System.out.println("INGRESE LA EDAD:");

        dragon.validarEdad(Integer.parseInt(scanner.nextLine()));
    }

    static void createCreeper(Creeper creeper, Scanner scanner) {

        System.out.println("Creating Creeper");

        // NOMBRE DEL PERSONAJE
        System.out.println("Choose the name");

        creeper.validarNombre(scanner.nextLine());

        // VIDA DEL PERSONAJE
        System.out.println("INGRESE LOS PUNTOS DE VIDA");

        creeper.asignarVida(Integer.parseInt(scanner.nextLine()));

        // PUNTOS MÁGICOS
        System.out.println("INGRESE EL MANÁ");

        creeper.magic_points = Integer.parseInt(scanner.nextLine());

        // EDAD
        System.out.println("INGRESE LA EDAD:");

        creeper.validarEdad(Integer.parseInt(scanner.nextLine()));
    }

    static void createCharacter(Character player_character, Scanner scanner) {

        System.out.println("CREATING CHARACTER");

        // NOMBRE DEL PERSONAJE
        System.out.println("INGRESE UN NOMBRE");

        player_character.validarNombre(scanner.nextLine());

        // VIDA DEL PERSONAJE
        System.out.println("INGRESE LOS PUNTOS DE VIDA");

        player_character.asignarVida(Integer.parseInt(scanner.nextLine()));

        // PUNTOS MÁGICOS
        System.out.println("INGRESE EL MANÁ");

        player_character.magic_points = Integer.parseInt(scanner.nextLine());

        // EDAD
        System.out.println("INGRESE LA EDAD:");

        player_character.validarEdad(Integer.parseInt(scanner.nextLine()));
    }


    static void showstats(Character player_character) {

        System.out.println("VER PERSONAJE");

        System.out.println("NOMBRE: " + player_character.mostrarNombre());
        System.out.println("HP: " + player_character.mostrarVida());
        System.out.println("MANÁ: " + player_character.magic_points);
        System.out.println("AGE: " + player_character.mostrarEdad());
    }
}