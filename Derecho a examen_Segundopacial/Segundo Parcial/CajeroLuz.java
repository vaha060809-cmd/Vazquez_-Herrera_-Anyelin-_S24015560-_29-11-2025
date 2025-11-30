import java.util.Scanner; 
public class CajeroLuz{
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
	int opcion;
	String continuar="si";
	double adeudo=100000;
	
		
		do{
		System.out.println("===========CAJERO AUTOMATICO===========");
		System.out.println("	Desea algun servicio:  " );
		continuar= sc.next();
		System.out.println("	=============== MENU===============");
		System.out.println("	1. Consulta. ");
		System.out.println("	2. Pago del mes. ");
		System.out.println("	3. Pago de adeudo. ");
		System.out.println("	4. Salir. ");
		System.out.println("	==================================  " );
		System.out.println("	Elija su servicio:  " );
		opcion= sc.nextInt();	
		
		switch(opcion) {
		
		case 1:
			System.out.println("	Tu adeudo actual es de  " + adeudo );
			break;
		
		case 2:
			System.out.println("	Tu pago del mes actual es de  " + adeudo );
			break;
		case 3:
			System.out.println("	Tu pago de adeudo actual es de  " + adeudo );
			break;
		case 4:
			System.out.println("	Gracias... " );
			break;
		default:
			
			System.out.println("	Opcion no valida.  " );
			break;
		}
		System.out.println("Deseas realizar otro servicio? si/no " );
		continuar= sc.next();	
	}while(continuar.equalsIgnoreCase("si"));
	
	System.out.println("	Gracias, vuelva pronto..  " );
	}
}