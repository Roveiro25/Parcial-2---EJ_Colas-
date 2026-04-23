import java.util.Scanner;

public class Menu {
 public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Metodos m = new Metodos();
        boolean seguir = true;

        while (seguir) {

            System.out.println("\n===== BANCO =====");
            System.out.println("1) Llegada cliente");
            System.out.println("2) Atender cliente");
            System.out.println("3) Ver siguiente");
            System.out.println("4) Ver cola");
            System.out.println("5) Mostrar turnos");
            System.out.println("6) Salir");

            int op = m.validarEntero(sc);

            switch (op) {

                case 1:
                    m.encolar(sc);
                    break;

                case 2:
                    m.desencolar();
                    break;

                case 3:
                    m.verSiguiente();
                    break;

                case 4:
                    m.verColaActual();
                    break;

                case 5:
                    m.mostrarTurnos();
                    break;

                case 6:
                    seguir = false;
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }
        }

        sc.close();
    }
    
}