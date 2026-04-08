import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Map.Entry;

public class App {
    final static Scanner SC = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        
        /* Creacion de datos para mi ejercicio */

        Protagonista PROTA = new Protagonista("Dani", 200, 30);
        PROTA.hablar();

        Enemigo enemigo1 = new Enemigo("Marco di Nicolas", 50, 40);
        Enemigo enemigo2 = new Enemigo("Allyson", 350, 45);
        Enemigo enemigo3 = new Enemigo("John Friday", 1, 150);
        Enemigo enemigo4 = new Enemigo("Argie Ralph", 1, 1);

        Map<String, Enemigo> malos = new HashMap<>();
        malos.put(enemigo1.getNombre(), enemigo1);
        malos.put(enemigo2.getNombre(), enemigo2);
        malos.put(enemigo3.getNombre(), enemigo3);
        malos.put(enemigo4.getNombre(), enemigo4);

        
        /* Ejecucion del programa */
        boolean huir = false;
        int ronda = 1;
        for (Entry<String, Enemigo> dupla : malos.entrySet()) {
            
            System.out.println("+++++++++++++++++++");
            System.out.println("+   Ronda  --- " + ronda);
            System.out.println("+   Enemigo --- " + dupla.getKey());
            System.out.println("+++++++++++++++++++");

            /* Combate */
            Enemigo aux = dupla.getValue();
            aux.hablar();

            while (huir == false && aux.getHP() > 0 && PROTA.getHP() > 0) {
                /* PROTA ATACA */
                int vida_enemigo = PROTA.atacar(aux.getHP());
                aux.setHP(vida_enemigo);
                System.out.println("--- Atacas.");
                System.out.println("Al enemigo le quedan " + vida_enemigo + " HP.");

                if (vida_enemigo > 0){
                    /* ENEMIGO ATACA */
                    int vida_prota = aux.atacar(PROTA.getHP());
                    PROTA.setHP(vida_prota);
                    System.out.println("--- Te atacan.");
                    System.out.println("Te quedan " + vida_prota + " HP.");
                }
                else{
                    System.out.println("Enemigo derrotado.");
                    PROTA.nuevaKill();
                }

                /* SI PROTA HP < 10 ---> OPCION DE HUIR */
                if (PROTA.getHP() < 10){
                    System.out.println("Estas muy debil. ¿Quieres huir? (Y)");
                    String respuesta = SC.nextLine();
                    if (respuesta.equalsIgnoreCase(("y"))){
                        huir = true;
                    }
                }

            }

            if (huir == true){
                PROTA.huir();
                break;
            }

            ronda++;

        }

    }
}
