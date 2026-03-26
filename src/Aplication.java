
import java.util.*;

public class Aplication {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.print(" Informe a nota do primeiro bimestre: ");
		double notaA;
		notaA = entrada.nextDouble();
		
		System.out.print(" Informe a nota do segundo bimestre: ");
		double notaB;
		notaB = entrada.nextDouble();
		
		double media;
		
		media= ((notaA*2)+(notaB*3))/(2+3);
		
		System.out.println(" A média das nosta dos dois bimestres é: "+ media);
		
	}

}
