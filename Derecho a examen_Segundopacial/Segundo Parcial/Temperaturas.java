import java.util.Scanner;
class Temperaturas{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("=== PROMEDIO DE TEMPERATURAS POR PAIS ===");
       
        String[] pais = new String[4];
        double[][] temperaturas = new double[4][3]; 
        double[] promedios = new double[4];
        double suma;
        int indiceMayor=0;
     
        for(int i=0;i<4;i++){
            System.out.println("\t---Ingrese el nombre del pais "+(i+1)+": ");
            pais[i]=sc.nextLine();
            for(int j=0;j<3;j++){
                System.out.println("\t---Ingrese la temperatura del trimestre "+(j+1)+": ");
                temperaturas[i][j]=sc.nextDouble();
            }
           
        }
    
        for(int i=0;i<4;i++){
            suma=0;
            for(int j=0;j<3;j++){
                suma+=temperaturas[i][j];
            }
            promedios[i]=suma/3;
        }
        //Pais con mayor temperatura
        for(int i=1;i<4;i++){
            if(promedios[i]>promedios[indiceMayor]){
                indiceMayor=i;
            }

        }
        //Mostrar resultados
        System.out.println("--- RESULTADOS ---");
        System.out.println("| País\t| mes 1\t| mes 2\t| mes 3\t|\tPromedio|");
        System.out.println("-----------------------------------------------------");
        for(int i=0; i<4; i++){
            System.out.printf("| %-10s |",pais[i]);
            for(int j=0;j<3;j++){
                System.out.printf("\t%.1f|", temperaturas[i][j]);
            }
            System.out.printf("\t%.2f|%n",promedios[i]);
        }
        System.out.println("-----------------------------------------------------");
        System.out.println("El país con mayor temperatura promedio es: "+pais[indiceMayor] + " con un promedio de: " + promedios[indiceMayor] + "°C");
        
    }
}