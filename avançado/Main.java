/**
 * Classe principal para execução do sistema de biblioteca.
 * 
 * Este programa simula um sistema de biblioteca que processa solicitações 
 * de empréstimo em lote, aplicando regras de negócio e gerando relatórios.
 * 
 * @author Sistema de Biblioteca
 * @version 1.0
 */
public class Main {
    
    /**
     * Método principal que inicia a execução do sistema.
     * 
     * @param args Argumentos da linha de comando (não utilizados)
     */
    public static void main(String[] args) {
        // Criar uma instância da biblioteca
        Biblioteca biblioteca = new Biblioteca();
        
        // Executar o processamento completo
        biblioteca.executar();
    }
}