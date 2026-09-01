public class Zombie extends Character{
    boolean canInfecctVillager = true;




    @Override
    public void atacar() {
        super.atacar();
        System.out.println("Te persigue y te pega con la pala ''dependiendo'' ':'v");
    }

    public void infectaraldeano(){
        System.out.println("Te mato, luego te infecto");
    }
}
