package aula19nov.att1;

public class Circulo implements 
    FormaGeometricaInterface {
    
    @Override
    public float calcularArea() {
        float raio = 7;
        float pi = 3;
        float resultado = pi * (raio * raio);
        return resultado;
    }
}
