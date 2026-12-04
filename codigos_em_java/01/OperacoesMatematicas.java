public class OperacoesMatematicas{
	
	public int calcMais(int num1, int num2){
		return num1 + num2;
	}
	public int calcMenos(int num1, int num2){
		return num1 - num2;
	}
	public float calcDivisao(float num1, float num2){
		if (num2 == 0){
			return 0;
		} else {
			return num1 / num2;
		}
	}
	public int calcMultiplicar(int num1, int num2){
		return num1 * num2;
	}
}
