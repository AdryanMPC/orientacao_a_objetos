public class Exemplo3{
	public static void main(String args[]){
		String cliente = "Humberto";
		
		Pet pet1 = new Pet();//isntância um objeto da classe Pet
		pet1.especie = "gato";
		pet1.nome = "Calvin";
		pet1.idade = 14;
			
		exibirMensagem(cliente, pet1);
	
		Pet pet2 = new Pet();
		pet2.especie = "paraguaio";
		pet2.nome = "Manueul";
		pet2.idade = 62;
	
		exibirMensagem(cliente, pet2);
	}
	
	public static void exibirMensagem(String cliente, Pet p){
		
		System.out.println("O nome do cliente é " + cliente	
			+ ", e possuí um " + p.especie 
			+ ", que se chama " + p.nome + " e tem " 
			+ p.idade + " anos. ");	
	}
	
}
