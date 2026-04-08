public class Protagonista implements Personaje {

    private String nombre;
    private int HP, ATK, kills;

    public Protagonista(String nombre, int HP, int ATK){
        this.nombre = nombre;
        this.HP = HP;
        this.ATK = ATK;
        this.kills = 0;
    }

    public Protagonista(String nombre, int HP, int ATK, int kills){
        this.nombre = nombre;
        this.HP = HP;
        this.ATK = ATK;
        this.kills = kills;
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int hP) {
        HP = hP;
    }

    public void nuevaKill(){
        this.kills++;
    }
    

    @Override
    public int atacar(int HP_oponente) {
       return HP_oponente - this.ATK;
    }

    @Override
    public void huir() {
        System.out.println("Chao. Soy " + this.nombre + " El Cobarde.");
    }

    @Override
    public void hablar() {
        System.out.println("Hola. Soy " + this.nombre + " El Valiente.");
    }
    
}
