import java.util.Scanner;
class Idiomas{
    public static void main(String[] args){
        System.out.println("\t=== CENTRO DE IDIOMAS ===");
        int[][] materias = new int[3][4];
        int[] estudiantes = new int[10];
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < 10; i++){
            System.out.println("\t--- ESTUDIANTE: "+ (i+1) + " ---");
           
            System.out.println("Ingrese el número del nivel: ");
            System.out.println("0 - Básico");
            System.out.println("1 - Medio");
            System.out.println("2 - Perfeccionamiento");
            int nivel = sc.nextInt();
            
            System.out.println("Ingrese el número del idioma: ");
            System.out.println("0 - Inglés");
            System.out.println("1 - Francés");
            System.out.println("2 - Alemán");
            System.out.println("3 - Ruso");
            int idioma = sc.nextInt();
            materias[nivel][idioma]++;
		}
        String[] niveles = {"Básico", "Medio", "Perfeccionamiento"};
        String[] idiomas = {"Inglés", "Francés", "Alemán", "Ruso"};
		System.out.println("\t--- RESULTADOS ---");
		for(int p = 0; p < 3; p++){
            for(int j=0; j < 4; j++){
                System.out.println("Nivel " + niveles[p] + ", Idioma " + idiomas[j] + ": " + materias[p][j] + " estudiantes.");
            }
        }
        
     
    }
}