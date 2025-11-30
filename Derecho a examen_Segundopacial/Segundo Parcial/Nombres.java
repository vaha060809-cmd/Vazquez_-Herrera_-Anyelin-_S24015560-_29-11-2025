import java.util.Scanner;
public class Nombres{
	public static void main(String args[]){
	Scanner sc = new Scanner(System.in);
 	int c=0;
	
		while ( c >=10 ){
		System.out.println( "Ingresa el nombre  "  + (c+1) + " :" );
		String nombre= sc.nextLine();
		System.out.println( " Nombre es: " + nombre );
		c++;
		}
	}
}
