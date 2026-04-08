public class Enemigo implements Personaje {

    private String nombre;
    private int HP, ATK;

    public Enemigo(String nombre, int HP, int ATK){
        this.nombre = nombre;
        this.HP = HP;
        this.ATK = ATK;
    }

    public String getNombre() {
        return nombre;
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int hP) {
        HP = hP;
    }

    @Override
    public int atacar(int HP_oponente) {
       return HP_oponente - this.ATK;
    }

    @Override
    public void hablar() {
        System.out.println("SOY " + this.nombre + " TU PEOR PESADILLA.");
    }

    @Override
    public void huir() {
        System.out.println("Ojala pudiese huir.");
    }
    
}
