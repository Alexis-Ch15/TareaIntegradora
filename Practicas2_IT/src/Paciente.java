public class Paciente {
    public String nombre;
    private String id;
    private int seguro;
    public int edad;
    private double precio;
    private int nconsultas;
    public int prioridad;

    public Paciente(String nombre, String id, int seguro, int edad, double precio, int nconsultas,int prioridad){
        this.nombre = nombre;
        this.edad = edad;
        this.prioridad = prioridad;
        setId(id);
        setNconsultas(nconsultas);
        setPrecio(precio);
        setSeguro(seguro);
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setSeguro(int seguro) {
        if (seguro > 0 && seguro<=3){
            this.seguro= seguro;
        }else{
            System.out.println("Ingreso invalido.");
        }
    }
    public void setPrecio(double precio){
        if (precio > 0){
            this.precio = precio;
        }else{
            System.out.println("Precio Invalido.");
        }
    }
    public void setNconsultas(int nconsultas){
        if (nconsultas > 0){
            this.nconsultas = nconsultas;
        }else{
            System.out.println("Numero invalido.");
        }
    }

    public String getId() {
        return id;
    }
    public int getSeguro() {
        return seguro;
    }

    public double getPrecio() {
        return precio;
    }

    public int getNconsultas() {
        return nconsultas;
    }

    public String tipseguro(){
        if (seguro ==1){
            return "Basico";
        }else if(seguro == 2){
            return "Premium";
        }else{
            return "Sin seguro";
        }
    }
    public double segMedico(){
        if (seguro == 1){
            return 0.1;
        }else if ( seguro == 2){
            return 0.2;
        }else{
            return 0;
        }
    }
    public String tiprioridad(){
        if (prioridad == 1){
            return "Atención Baja";
        } else if (prioridad == 2) {
            return "Atención Leve";
        }else if(prioridad == 3){
            return "Atención moderada";
        } else if (prioridad == 4) {
            return "Atención urgente";
        }else{
            return "Atención critica";
        }
    }

    public double costoFinal(){
        double descuento = segMedico();
        return (precio*nconsultas) - (precio * nconsultas * descuento);
    }

    public String mensaje(){
        if (prioridad == 5 || prioridad == 4){
            return "Atención inmediata requerida";
        } else if (prioridad == 3) {
            return "Segimiento necesario";
        }else{
            return "Control regular";
        }
    }
    public void mostrar(){
        String prio = tiprioridad();
        String seg = tipseguro();
        double total = costoFinal();
        String mensaj = mensaje();
        System.out.println("Tabla de datos del paciente");
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Tipo de seguro: " + seg);
        System.out.println("Edad: " + edad);
        System.out.println("Costo de consulta: " + precio);
        System.out.println("Número de consultas: " + nconsultas);
        System.out.println("Prioridad: "+ prio);
        System.out.println("------------------------");
        System.out.println("Costo Total: " + total);
        System.out.println("Mensaje de atención: " + mensaj);
    }
}