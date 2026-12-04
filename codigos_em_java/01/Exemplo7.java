public class Exemplo7{
	public static void main(String args[]){
		
		//operadores lógicos: && -> AND, || -> OR, ! -> NOT
		//operadores relacionais: == -> igual, != -> diferente, >, <, >=, <=
		// = -> atribuição
		//valores numérico se compara com ==
		//Strings se compara com "equals"
		
		if(args.length < 2){
			System.out.println("Precisa de 2 parâmetros");
			System.exit(0);
		}
		
		int val1 = Integer.parseInt(args[0]);
		int val2 = Integer.parseInt(args[1]);
		
		if ((val1 < 5) && (val2 != 2)){
			System.out.println("Entrou no if");
		} else if (val2 > 5){
			System.out.println("Entrou no else-if");
		} else {
			System.out.println("Entrou no else");
		}
		
		int val = 2;
		switch (val){
			case 1:
			case 2:
				System.out.println("1 ou 2");
				break;
			case 3:
				System.out.println("3");
				break;
			default:
				System.out.println("Outro valor");
		
		String resp = "s";
		switch (resp.toUpperCase()){
			case "S":
				System.out.println("Sim");
				break;
			case "N":
				System.out.println("Não");
				break;
			default:
				System.out.println("Outra resposta");
		}
		}
	}
}
