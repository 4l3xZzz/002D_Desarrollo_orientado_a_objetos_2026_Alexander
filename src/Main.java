import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        showmenu();

    }
    
    static void showmenu(){
        Character player_character = new Character();
        Scanner scanner = new Scanner(System.in);
        System.out.println("****WELCOME TO THE SEVEN KINGDOMS****");
        boolean flag_menu = true;

        while (flag_menu) { 
        System.out.println("1.- CREATE CHARACTER");
        System.out.println("2.- VISUALIZE CHARACTER");
        System.out.println("3.- EXIT");

        System.out.println("CHOOSE AN OPTION");

        
        String user_option = scanner.nextLine();

        System.out.println("La opcion del usuario es " + user_option);

        switch (user_option) {
            case "1":
                System.out.println("CREATING CHARACTER");
                System.out.println("WHATS IS THE NAME OF YOUR CHARACTER?");
                player_character.name = scanner.nextLine();
                System.out.println("THE NAME OF YOUR CHARACTER IS " + player_character.name);

                System.out.println("WHATS IS THE HIT POINTS OF YOUR CHARACTER?");
                player_character.hit_point = Integer.parseInt(scanner.nextLine());
                System.out.println("THE HIT POINTS OF YOUR CHARACTER IS " + player_character.hit_point);

                System.out.println("WHATS IS THE MAGIC POINTS OF YOUR CHARACTER?");
                player_character.magic_point = Integer.parseInt(scanner.nextLine());
                System.out.println("THE MAGIC POINTS OF YOUR CHARACTER IS " + player_character.magic_point);


                break;

            case "2":
                System.out.println("Ver personaje");

                System.out.println("NAME: " + player_character.name);
                System.out.println("HIT POINTS: " + player_character.hit_point);
                System.out.println("MAGIC POINTS: " + player_character.magic_point);
                break;


            case "3":
                System.out.println("Thanks for playing, see you later");
                flag_menu = false;
                break;
        
            default:
                System.out.println("Invalid Option");
                break;
        }
        
        }
    }
}
