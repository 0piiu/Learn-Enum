package enumsJava;

import java.util.Locale;
import java.util.Scanner;


public class EnumsMain {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		String planeta;
		/*listar os valores da enum 
		 
			for(EnumPlanetas p: EnumPlanetas.values()){ 
				 System.out.printf("%s%n", p);
			}*/
			
			System.out.println("Para qual planeta deseja viajar?");
			planeta = sc.next().toUpperCase();
				
		sc.close();
		
		ClasseTesteEnum teste = new ClasseTesteEnum(planeta);
		
		teste.viajarPlaneta();
		
	}
}
