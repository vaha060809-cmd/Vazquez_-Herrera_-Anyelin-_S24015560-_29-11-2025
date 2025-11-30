import java.util.Scanner; 
public class Estudiantes{
	public static void main(String args[]){
	Scanner sc= new Scanner(System.in);
	int calf=0, aprobados=0, reprobados=0;
	double suma=0;
		for(int i=1; i<=5; i++){
			System.out.println("Ingresa la calificacion del estudiante:" + i + ":");
			calf=sc.nextInt();
				suma += calf;
				if(calf>=6){
				aprobados++;
				}else{
				reprobados++;
				}
		}
		double promedio = suma / 5;
		System.out.println("Total de estudiantes aprobados:" + aprobados );
		System.out.println("Total de estudiantes reprobados:" + reprobados );
		System.out.println("Promedo grupal:" + promedio );
	}
}