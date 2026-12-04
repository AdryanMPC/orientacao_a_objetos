package aula19nov.att1;

public class Retangulo
    implements FormaGeometricaInterface {
    
    @Override 
    public float calcularArea() {
        float base = 7;
        float altura = 14;
        float resultado = base * altura;
        return resultado;
    }
}