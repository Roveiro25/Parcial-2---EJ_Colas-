public class Obj {

  
  private int id;
    private String nombre;
    private String tipoServicio;
    private int horaLlegada;
    private boolean atendido;

    public Obj(int id, String nombre, String tipoServicio, int horaLlegada) {
        this.id = id;
        this.nombre = nombre;
        this.tipoServicio = tipoServicio;
        this.horaLlegada = horaLlegada;
        this.atendido = false;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipoServicio() { return tipoServicio; }
    public int getHoraLlegada() { return horaLlegada; }
    public boolean isAtendido() { return atendido; }

    public void setAtendido(boolean atendido) {
        this.atendido = atendido;
    }

    public void mostrar() {
        System.out.println("Turno #" + id + " | " + nombre +
                " | Servicio: " + tipoServicio +
                " | Hora: " + horaLlegada +
                " | " + (atendido ? "Atendido" : "En espera"));
        System.out.println("---------------------------");
    }
    
}
