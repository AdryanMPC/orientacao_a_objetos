// Interface: define QUAIS métodos a classe deve ter, mas não diz COMO eles funcionam
public interface ImportacaoArquivos {
    // Lê o arquivo de configuração (tipo, sigla e preço por kg)
    // "throws Exception" avisa que o método pode dar erro (ex: arquivo não encontrado)
    public void carregarConfiguracoes(String arqConfig) throws Exception;

    // Lê o arquivo de encomendas e guarda nos vetores
    public void importarDados(String arqDadosEntrada) throws Exception;
}
