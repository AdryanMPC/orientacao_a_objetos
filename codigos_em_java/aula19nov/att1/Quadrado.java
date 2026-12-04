package aula19nov.att1;

public class Quadrado implements 
    FormaGeometricaInterface {
    
    @Override 
    public float calcularArea() {
        float lado = 7;
        float resultado = lado * lado;
        return resultado;
    }
}
