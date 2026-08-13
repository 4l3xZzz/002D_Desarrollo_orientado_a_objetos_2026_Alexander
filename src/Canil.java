public class Canil {
    
public static void main(String[] args) {
     
    System.out.println("***Bienvenido al Caníl***");

    Perro perro_del_profe = new Perro();
    perro_del_profe.nombre = "Gimli";
    perro_del_profe.edad = 6;
    perro_del_profe.peso = 40.5;
    perro_del_profe.tiene_vacuna = false;

    Perro perro_del_alex = new Perro();
    perro_del_alex.nombre = "Sasha";
    perro_del_alex.edad = 2;
    perro_del_alex.peso = 42;
    perro_del_alex.tiene_vacuna = true;

    if (perro_del_alex.edad > 2) {
        System.out.println("Su perro tiene más de 2 años. Su edad es " + perro_del_alex.edad);
    } else {
        System.out.println("Su perro no tiene más de 2 años. Su edad es " + perro_del_alex.edad);
    }

    if (perro_del_alex.peso > 20) {
        System.out.println("Tu perro esta guatoncito. Tu perro pesa " + perro_del_alex.peso);
    } else {
        System.out.println("Tiene un peso promedio. Su peso es de " + perro_del_alex.peso);
    }

    if (perro_del_alex.tiene_vacuna = true){
        System.out.println("Para su fortuna el perro puede ingresar debido a que se encuentra vacunado");
    } else {
        System.out.println("Para su infortunio su perro no puede ingresar debido a que no esta vacunado");
    }
 System.out.println("***Gracias por su visita***");
}

}
