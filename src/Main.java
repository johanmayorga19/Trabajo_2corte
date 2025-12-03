import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Triqui");
            System.out.println("2. Calculadora");
            System.out.println("3. Ahorcado");
            System.out.println("4. Parejas Locas");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch(opcion) {
                case 1: jugarTriqui(); break;
                case 2: calculadora(); break;
                case 3: ahorcado(); break;
                case 4: parejasLocas(); break;
                case 5: System.out.println("Saliendo del programa..."); break;
                default: System.out.println("Opción no válida.");
            }

        } while(opcion != 5);
    }