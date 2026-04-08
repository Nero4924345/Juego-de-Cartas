package auxiliar;
import java.util.Random;

public class LogicaJuego {
   
    public int[] getCardNumbers(String dificultad) {
        int pares = obtenerPares(dificultad);
        int  totalCartas = pares * 2;
        //  Arreglo para almacenar los numeros aleatorios
       int[] numbers = new int[totalCartas];
       // Contador para verificar cuantas veces se han agregado numeros al arreglo
       int count = 0;
       Random r = new Random();

        while (count < totalCartas) {
            int na = r.nextInt(8) + 1; // 1..8

            int nvz = 0; // Contador para verificar cuantas veces se ha agregado el numero aleatorio al arreglo
            for (int i = 0; i < totalCartas; i++) {
                if (numbers[i] == na) {
                    nvz++;
                }
            }

            if (nvz < 2) {
                numbers[count] = na;
                count++;
            }
        }

        return numbers;
    }
    private int obtenerPares(String dificultad){
        // La interfaz actual tiene 16 botones (tablero 4x4), por eso se mantienen 8 pares.
        switch (dificultad) {
            case ConfigJuego.FACIL:
                return 4; // 4 pares (8 cartas)
            case ConfigJuego.MEDIO:
                return 6; // 6 pares (12 cartas)
            case ConfigJuego.DIFICIL:
                return 8; // 8 pares (16 cartas)
            default:
                return 4; // Valor por defecto para dificultad facil
        }
    }
}