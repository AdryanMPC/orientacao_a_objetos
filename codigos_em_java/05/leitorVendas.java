import java.io.BufferedReader;
import java.io.FileReader;

public class leitorVendas {
    public static void main(String[] args) throws Exception{
        String nomeArqEntrada = "vendas.csv";
        BufferedReader arqLeitura = new BufferedReader(
            new FileReader(nomeArqEntrada));
        
        arqLeitura.close();
        
        int colunaAlvo = 0;
        int linhaAtual = 0;
        int  linhaAlvo = 0;
        int         tv = 0;
        float    total = 0;
        float       va = 0;
        float       vp = 0;
        String stringV = "V";
        String stringP = "P";
        String linha;
        

        //mostrando somente 1 campo
        arqLeitura = new BufferedReader(
            new FileReader(nomeArqEntrada));
        linha = arqLeitura.readLine();
        //percorre a lista
        while ((linha = arqLeitura.readLine()) != null) {
            
            if (linhaAtual == linhaAlvo) {
                String[] campos = linha.split(",");
                colunaAlvo = 2;
                if (colunaAlvo < campos.length) {
                        String resultadoBusca = campos[colunaAlvo];
                        String centavos = campos[3];
                        total = total + Float.parseFloat(resultadoBusca) + (Float.parseFloat(centavos)/100);
                    }
            }
            if (linhaAtual == linhaAlvo) {
                String[] campos = linha.split(",");
                colunaAlvo = 4;
                if (colunaAlvo < campos.length) {
                        String resultadoBusca = campos[colunaAlvo];
                        //teste da saida
                        //System.out.println(resultadoBusca);
                        if (resultadoBusca.equals(stringV)) {
                            if (2 < campos.length) {
                                String resultadoBusca2 = campos[2];
                                String centavos = campos[3];
                                va = va + Float.parseFloat(resultadoBusca2) + (Float.parseFloat(centavos)/100);
                        }
                    }
                }
            }
            if (linhaAtual == linhaAlvo) {
                String[] campos = linha.split(",");
                colunaAlvo = 4;
                if (colunaAlvo < campos.length) {
                        String resultadoBusca = campos[colunaAlvo];
                        //teste da saida
                        //System.out.println(resultadoBusca);
                        if (resultadoBusca.equals(stringP)) {
                            if (2 < campos.length) {
                                String resultadoBusca2 = campos[2];
                                String centavos = campos[3];
                                vp = vp + Float.parseFloat(resultadoBusca2) + (Float.parseFloat(centavos)/100);
                        }
                    }
                }
            }
            tv++;
        }
        arqLeitura.close();

        System.out.println("O total de vendas é de:                " + tv );
        System.out.printf("O valor total das vendas é de:         %.2f\n", total);
        System.out.printf("O valor total das vendas a vista é de: %.2f\n", va);
        System.out.printf("O valor total das vendas a prazo é de: %.2f\n", vp);
    }
}
