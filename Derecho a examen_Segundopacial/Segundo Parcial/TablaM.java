import java.util.Scanner;
public class TablaM{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n;
	System.out.print("Ingresa un numero entero:");
	 n = sc.nextInt();
	
	System.out.println("Tabla del " + n + ":");
		for(int i = 1; i <= 10; i++){
		 System.out.println(n + " x " + i + " = " + (n*i));
		}
	}
}