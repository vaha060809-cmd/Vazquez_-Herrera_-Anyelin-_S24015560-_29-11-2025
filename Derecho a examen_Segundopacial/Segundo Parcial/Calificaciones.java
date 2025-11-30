import java.util.Scanner;


public class Calficaciones {
    
	public static void main(String[] args) {
        
	Scanner sc = new Scanner(System.in);
        
	int[] calf = new int[6];
        
	int suma = 0;

      
		for(int i = 0; i < 6; i++){
            
		calf[i] = sc.nextInt();
            
		suma += calf[i];
        
		}	
		double promedio = suma / 6.0;

        
		System.out.println(" Las Calificaciones son:");
        
		for(int i = 0; i < 6; i++){
           
		 System.out.println(calf[i]);
       
		 }

 
		 System.out.println("El Promedio es: " + promedio);
  
	}

}