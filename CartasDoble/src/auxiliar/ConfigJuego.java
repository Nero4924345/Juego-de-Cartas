package auxiliar;

public class ConfigJuego {
    public static final String FACIL = "FACIL";
    public static final String MEDIO = "MEDIO";
    public static final String DIFICIL = "DIFICIL";
    //Clase para configurar los puntos de acierto segun la dificultad
public static int puntosAcierto(String dificultad) {
        switch (dificultad) {
            case FACIL:
                return 20;
            case MEDIO:
                return 30;
            case DIFICIL:
                return 40;
            default:
                return 20; // Valor por defecto para dificultad facil
        }
    }
    //Clase para configurar los puntos de error segun la dificultad
    public static int puntosError(String dificultad) {
        switch (dificultad) {
            case FACIL:
                return 10;
            case MEDIO:
                return 20;
            case DIFICIL:
                return 30;
            default:
                return 10; // Valor por defecto para dificultad facil
        }
    }
}