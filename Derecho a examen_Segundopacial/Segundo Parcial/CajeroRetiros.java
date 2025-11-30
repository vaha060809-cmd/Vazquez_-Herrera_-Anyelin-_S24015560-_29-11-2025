import java.util.Scanner; 
public class CajeroRetiros{
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
	double saldo=5000, retiro, saldoA;
	String seguir="si";
		do{
		System.out.println("===========CAJERO AUTOMATICO===========");
		System.out.println("Tu saldo actual es de " + saldo);
		System.out.print("Ingresa la cantidad a retirar:");
		retiro= sc.nextDouble(); 
		
			if(retiro<=saldo){
			saldoA=saldo-retiro;
			System.out.println("Tu retiro ha sido exitoso.  ");	
			System.out.println("Tu saldo actual es de " + saldoA );
			}
			else
			{
			System.out.println( "Tu saldo es insuficiente. ");
			}
		System.out.print( "Deseas volver a retirar?");
		seguir=sc.next();
		}while(seguir.equalsIgnoreCase("si"));
		System.out.println("Vuelva pronto");
	}
}	