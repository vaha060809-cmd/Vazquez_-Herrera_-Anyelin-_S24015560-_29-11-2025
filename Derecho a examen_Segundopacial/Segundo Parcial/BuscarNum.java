import java.util.Scanner;


public class BuscarNum {
    
	public static void main(String[] args) {
        
	Scanner sc = new Scanner(System.in);
       
	 int[] nums = new int[8];

       
		 for(int i = 0; i < 8; i++){
           
		 nums[i] = sc.nextInt();
       
		 }

        
		int buscar = sc.nextInt();
        
		boolean existe = false;

       
			 for(int i = 0; i < 8; i++){
            
			 if(nums[i] == buscar){
                
			existe = true;
           
			 }
        
		}

        
		if(existe) System.out.println("Sí existe");
        
		else System.out.println("No existe");
   
	}

}