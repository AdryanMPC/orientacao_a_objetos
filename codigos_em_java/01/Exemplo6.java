public class Exemplo6{
	public static void main(String[] args){
		
		int qtde = 5;
		
		//para
		
		System.out.println("Repetição do tipo for");
		for (int i = 0; i < qtde; i++){
			System.out.println(i);
		}
		
		//enquanto
		
		System.out.println("Repetição do tipo while");
		int cont = 0;
		while (cont <= qtde){
			System.out.println(cont);
			cont++;
		}
		
		//faça enquanto
		System.out.println("Repetição do tipo do-while");
		int socorro = 0;
		do {
			System.out.println(socorro);
			socorro++;
		} while (socorro <= qtde);
	}
}
