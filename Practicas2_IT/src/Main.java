import java.util.Scanner;
public class Main {
    public static void main(String[] arg){
        Scanner sc = new Scanner(System.in);
        System.out.println("Registro de paciente");
        System.out.println("Ingrese el nombre: ");
        String nombre = sc.nextLine();
        System.out.println("Ingrese su ID: ");
        String id = sc.nextLine();
        System.out.println("Ingrese su tipo de seguro(1.Basico 2.Premium 3. Sin Seguro)");
        int seguro = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese su edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese el precio de la consulta: ");
        double precio = sc.nextDouble();
        sc.nextLine();
        System.out.println("Ingrese el numero de consultas realizadas");
        int consul = sc.nextInt();
        sc.nextLine();
        System.out.println("Ingrese la prioridad de su asunto(1-5):");
        int prio = sc.nextInt();
        sc.nextLine();
        Paciente p1 = new Paciente(nombre,id,seguro,edad,precio,consul,prio);
        p1.mostrar();
    }
}