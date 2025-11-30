import java.util.Scanner;
class TiendaRopa{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("== TIENDA DE ROPA ==");
        
        String[][] articulos = new String [3][3];
       
        for(int i=0; i<articulos.length; i++){
            System.out.println("\t--- Articulo " + (i+1) + " ---");
            System.out.println("Ingrese los datos del articulo " + (i+1) + ":");
            System.out.print("Nombre: ");
            articulos[i][0] = sc.nextLine();
            System.out.print("Talla: ");
            articulos[i][1] = sc.nextLine();
            System.out.print("Color: ");
            articulos[i][2] = sc.nextLine();
        }
       
        System.out.println("--- ARTICULOS INGRESADOS ---");
        System.out.println("| Articulo| Talla\t| Color\t|");
        System.out.println("-----------------------------");
        for(int i=0; i<articulos.length; i++){
            System.out.printf("| %-10s\t| %-4s\t| %-8s\t|%n", articulos[i][0], articulos[i][1], articulos[i][2]);
        }
        
    }
}