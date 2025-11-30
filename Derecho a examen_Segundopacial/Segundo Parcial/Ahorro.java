import java.util.Scanner;
public class Ahorro{
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	double ahorroM=500, ahorro=0;
	
		for(int mes = 1; mes <= 12; mes++){
		 ahorro += ahorroM;
		ahorro += ahorro * 0.09/12;
		}
	System.out.println("Ahorro total de todo el anio:" + ahorro);
	}
}
