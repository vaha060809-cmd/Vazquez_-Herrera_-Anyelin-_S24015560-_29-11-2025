import java.util.Scanner;
class Atletas{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\t=== COMPETICION NACIONAL ===");
        
        String[][] atletas = new String[5][3];
        double[] tiempo = new double[5];
        int mejorTiempo = 0;
     
        for (int i = 0; i < atletas.length; i++) {
            System.out.println("--- Ingrese los datos del Atleta " + (i + 1) + " ---");
            System.out.print("Nombre: ");
            atletas[i][0] = sc.nextLine();
            System.out.print("Apellido: ");
            atletas[i][1] = sc.nextLine();
            System.out.print("Especialidad: ");
            atletas[i][2] = sc.nextLine();
            System.out.print("Tiempo (segundos): ");
            tiempo[i] = sc.nextDouble();
            sc.nextLine(); // limpiar buffer
           
            if (tiempo[i] < tiempo[mejorTiempo]) {
                mejorTiempo = i;
            }
        }
      
        System.out.println("\t--- RESULTADOS DE LA COMPETICION ---");
        System.out.println("| Nombre\t| Apellido\t| Especialidad\t| Tiempo (s)\t|");
        System.out.println("------------------------------------------------------------");
        for (int i = 0; i < atletas.length; i++) {
            if(i == mejorTiempo){
                System.out.printf("| %-8s\t| %-8s\t| %-12s\t| %.1f\t|  <-- MEJOR TIEMPO :D\n", atletas[i][0], atletas[i][1], atletas[i][2], tiempo[i]);
            } else {
                System.out.printf("| %-8s\t| %-8s\t| %-12s\t| %.1f\t|\n", atletas[i][0], atletas[i][1], atletas[i][2], tiempo[i]);
            }
        }
      
    }
}