package enumsJava;

public class ClasseTesteEnum {

	EnumPlanetas planeta;
	
	// criando construtor da classe
	
	ClasseTesteEnum(String planeta){
		this.planeta = EnumPlanetas.valueOf(planeta);  // o metodo valueOf, converte valores tipo string para enum
	};
	
	
	public void viajarPlaneta() {
		switch(planeta) {
			case MERCÚRIO:
				System.out.println("Muito quente por la");
			break;
			case  VÊNUS:
				System.out.println("Entre mercurio e terra");
			break;
			case  TERRA:
				System.out.println("Aqui mesmo, onde estamos");
			break;
			case  MARTE:
				System.out.println("Paixao de Elon");
			break;
			case JÚPTER:
				System.out.println("O maior");
			break;
			case SATURNO:
				System.out.println("Anéis de saturno");
			break;
			case  URANO:
				System.out.println("Gigante gasoso");
			break;
			default:
				System.out.println("Passagens esgotadas");
		}
	}
}
