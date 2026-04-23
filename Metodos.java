import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class Metodos {
private Queue<Obj> filaEspera;
    private List<Obj> atendidos;
    private int contadorTurnos;

    public Metodos() {
        filaEspera = new LinkedList<>();
        atendidos = new ArrayList<>();
        contadorTurnos = 1;
    }

    // VALIDAR ENTERO
    public int validarEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Digite un numero valido:");
            sc.nextLine();
        }
        int num = sc.nextInt();
        sc.nextLine(); // limpiar buffer
        return num;
    }

    // 1. ENCOLAR
    public void encolar(Scanner sc) {

        System.out.println("Nombre:");
        String nombre = sc.nextLine();

        while (nombre.isEmpty()) {
            System.out.println("No puede estar vacio. Digite nombre:");
            nombre = sc.nextLine();
        }

        System.out.println("Tipo de servicio:");
        String tipo = sc.nextLine();

        while (tipo.isEmpty()) {
            System.out.println("No puede estar vacio. Digite servicio:");
            tipo = sc.nextLine();
        }

        System.out.println("Hora llegada:");
        int hora = validarEntero(sc);

        while (hora < 0) {
            System.out.println("Hora invalida. Digite nuevamente:");
            hora = validarEntero(sc);
        }

        Obj nuevo = new Obj(contadorTurnos++, nombre, tipo, hora);
        filaEspera.offer(nuevo);

        System.out.println("Cliente agregado correctamente");
    }

    // 2. ATENDER (DESENCOLAR)
    public void desencolar() {

        if (filaEspera.isEmpty()) {
            System.out.println("No hay clientes");
            return;
        }

        Obj o = filaEspera.poll();
        o.setAtendido(true);
        atendidos.add(o);

        System.out.println("Cliente atendido:");
        o.mostrar();
    }

    // 3. SIGUIENTE
    public void verSiguiente() {

        if (filaEspera.isEmpty()) {
            System.out.println("Cola vacia");
            return;
        }

        System.out.println("Siguiente cliente:");
        filaEspera.peek().mostrar();
    }

    // 4. MOSTRAR COLA
    public void verColaActual() {

        if (filaEspera.isEmpty()) {
            System.out.println("Cola vacia");
            return;
        }

        for (Obj o : filaEspera) {
            o.mostrar();
        }
    }

    // 5. MOSTRAR TURNOS
    public void mostrarTurnos() {

        System.out.println("===== PENDIENTES =====");
        if (filaEspera.isEmpty()) {
            System.out.println("Sin pendientes");
        } else {
            for (Obj o : filaEspera) {
                o.mostrar();
            }
        }

        System.out.println("===== ATENDIDOS =====");
        if (atendidos.isEmpty()) {
            System.out.println("Nadie atendido");
        } else {
            for (Obj o : atendidos) {
                o.mostrar();
            }
        }
    }
 

}