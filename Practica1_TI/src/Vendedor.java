public class Vendedor {
    public String nombre;
    public String area;
    private double comision;
    private double ventas;
    public int meta;

    public Vendedor(String nombre, String area,double ventas,double comision, int meta){
        this.nombre = nombre;
        this.area = area;
        setVentas(ventas);
        setComision(comision);
        setMeta(meta);
    }

    public void setComision(double comision){
        if(comision > 0 && comision <= 100) {
            this.comision = comision;
        }else{
            System.out.println("Comision fuera de rango(0-100)");
        }
    }
    public void setVentas(double ventas) {
        if (ventas >= 0) {
            this.ventas = ventas;
        }else{
            System.out.println("Ingrese un valor valido.");
        }
    }
    public void setMeta(int meta) {
        if (meta >= 0 && meta <= 100) {
            this.meta = meta;
        }else{
            System.out.println("Valor fuera del rango(0-100).");
        }
    }
    public double getVentas() {
        return ventas;
    }

    public double getComision() {
        return comision;
    }
    public String observacion(){
        if(meta < 70){
            return "Se requiere seguimiento comercial";
        } else if ((meta>=70)&&(meta<90)) {
            return "Vendedor con desempeño aceptable";
        }else{
            return "Vendedor con desempeño sobresaliente";
        }
    }

    public double valorComision(){
        return (comision*ventas)/100;
    }
    public double ingresoTotales(){
        double montoComision = valorComision();
        return montoComision + ventas;
    }
    public void mostrar(){
        String ob = observacion();
        double comi = valorComision();
        double total = ingresoTotales();
        System.out.println("Reporte de empleados");
        System.out.println("Nombre: "+ nombre);
        System.out.println("Area de trabajo: "+ area);
        System.out.println("Ventas totales: "  + ventas);
        System.out.println("Porcentaje de Comision: " + comision);
        System.out.println("Comision: " + comi);
        System.out.println("Ingresos totales: " + total);
        System.out.println("Cumplimiento de meta: " + meta);
        System.out.println("Observation: "+ ob);
    }
}
