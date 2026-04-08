package auxiliar;
import java.util.Random;

public class NewMain {
    public static void main(String[] args) throws Exception {
        //  Arreglo para almacenar los numeros aleatorios
       int[] numbers = new int[16];
       // Contador para verificar cuantas veces se han agregado numeros al arreglo
       int count = 0;
//  Recorro el arreglo para verificar si el numero ya esta en el arreglo
       while (count < 16) {
              Random r = new Random();
              //  Variable para generar un numero aleatorio entre 1 y 8
                int na = r.nextInt(8)+1;
                //  Variable para verificar si el numero ya esta en el arreglo
           int nvr = 0;
//  Recorro el arreglo para verificar si el numero ya esta en el arreglo
           for (int i = 0; i < numbers.length; i++) {
               if (numbers[i] == na) {
                   nvr++;
               }

           }
           //  Si el numero aparece menos de 2 veces, lo agrego al arreglo
           if (nvr < 2) {
               numbers[count] = na;//  Agrego el numero al arreglo
               count++;//  Incremento el contador
           }
          
       }
        for (int i = 0; i < numbers.length; i++){
                System.out.print(numbers[i] + " ");
           }
    }
}

