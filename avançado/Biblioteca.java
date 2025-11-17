import java.io.*;
import java.util.*;

/**
 * Classe principal que representa o sistema da biblioteca.
 * Responsável por carregar dados, processar solicitações e gerar relatórios.
 */
public class Biblioteca {
    private Map<String, Livro> catalogo;
    private Map<String, Membro> membros;
    private List<String> emprestimosSucesso;
    private List<String> emprestimosFalha;
    
    /**
     * Construtor da classe Biblioteca.
     */
    public Biblioteca() {
        this.catalogo = new HashMap<>();
        this.membros = new HashMap<>();
        this.emprestimosSucesso = new ArrayList<>();
        this.emprestimosFalha = new ArrayList<>();
    }
    
    /**
     * Carrega o catálogo de livros a partir do arquivo catalogo.txt.
     * 
     * @param nomeArquivo O nome do arquivo contendo o catálogo
     * @throws IOException Se houver erro na leitura do arquivo
     */
    public void carregarCatalogo(String nomeArquivo) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(",");
                if (partes.length == 3) {
                    String id = partes[0].trim();
                    String titulo = partes[1].trim();
                    String autor = partes[2].trim();
                    
                    Livro livro = new Livro(id, titulo, autor);
                    catalogo.put(id, livro);
                }
            }
        }
        System.out.println("Catálogo carregado: " + catalogo.size() + " livros");
    }
    
    /**
     * Carrega os membros da biblioteca a partir do arquivo membros.txt.
     * 
     * @param nomeArquivo O nome do arquivo contendo os membros
     * @throws IOException Se houver erro na leitura do arquivo
     */
    public void carregarMembros(String nomeArquivo) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(",");
                if (partes.length == 3) {
                    String id = partes[0].trim();
                    String nome = partes[1].trim();
                    int limite = Integer.parseInt(partes[2].trim());
                    
                    Membro membro = new Membro(id, nome, limite);
                    membros.put(id, membro);
                }
            }
        }
        System.out.println("Membros carregados: " + membros.size() + " membros");
    }
    
    /**
     * Processa as solicitações de empréstimo a partir do arquivo solicitacoes.txt.
     * 
     * @param nomeArquivo O nome do arquivo contendo as solicitações
     * @throws IOException Se houver erro na leitura do arquivo
     */
    public void processarSolicitacoes(String nomeArquivo) throws IOException {
        int numeroLinha = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            
            while ((linha = reader.readLine()) != null) {
                numeroLinha++;
                String[] partes = linha.split(",");
                
                if (partes.length == 2) {
                    String idMembro = partes[0].trim();
                    String idLivro = partes[1].trim();
                    
                    processarSolicitacao(idMembro, idLivro, numeroLinha);
                }
            }
        }
        System.out.println("Solicitações processadas: " + numeroLinha);
    }
    
    /**
     * Processa uma solicitação individual de empréstimo.
     * 
     * @param idMembro O ID do membro solicitante
     * @param idLivro O ID do livro solicitado
     * @param numeroLinha O número da linha sendo processada (para debug)
     */
    private void processarSolicitacao(String idMembro, String idLivro, int numeroLinha) {
        // Verificar se o membro existe
        Membro membro = membros.get(idMembro);
        if (membro == null) {
            String falha = String.format("%s,%s,Membro nao cadastrado", idMembro, idLivro);
            emprestimosFalha.add(falha);
            System.out.println("Linha " + numeroLinha + " - FALHA: " + falha);
            return;
        }
        
        // Verificar se o livro existe no catálogo
        Livro livro = catalogo.get(idLivro);
        if (livro == null) {
            String falha = String.format("%s,%s,Livro nao encontrado no catalogo", idMembro, idLivro);
            emprestimosFalha.add(falha);
            System.out.println("Linha " + numeroLinha + " - FALHA: " + falha);
            return;
        }
        
        // Verificar se o livro já está emprestado
        if (livro.isEstaEmprestado()) {
            String falha = String.format("%s,%s,Livro ja esta emprestado", idMembro, idLivro);
            emprestimosFalha.add(falha);
            System.out.println("Linha " + numeroLinha + " - FALHA: " + falha);
            return;
        }
        
        // Verificar se o membro já atingiu o limite de empréstimos
        if (!membro.podeEmprestar()) {
            String falha = String.format("%s,%s,Limite de emprestimos atingido", idMembro, idLivro);
            emprestimosFalha.add(falha);
            System.out.println("Linha " + numeroLinha + " - FALHA: " + falha);
            return;
        }
        
        // Se chegou até aqui, o empréstimo é um sucesso
        livro.setEstaEmprestado(true);
        membro.adicionarLivroEmprestado(livro);
        
        String sucesso = String.format("%s,%s,%s", idMembro, idLivro, livro.getTitulo());
        emprestimosSucesso.add(sucesso);
        System.out.println("Linha " + numeroLinha + " - SUCESSO: " + sucesso);
    }
    
    /**
     * Gera os arquivos de relatório de empréstimos bem-sucedidos e falhados.
     * 
     * @throws IOException Se houver erro na escrita dos arquivos
     */
    public void gerarRelatorios() throws IOException {
        // Gerar arquivo de sucessos
        try (PrintWriter writer = new PrintWriter(new FileWriter("emprestimos_sucesso.txt"))) {
            for (String sucesso : emprestimosSucesso) {
                writer.println(sucesso);
            }
        }
        System.out.println("Arquivo emprestimos_sucesso.txt gerado com " + emprestimosSucesso.size() + " registros");
        
        // Gerar arquivo de falhas
        try (PrintWriter writer = new PrintWriter(new FileWriter("emprestimos_falha.txt"))) {
            for (String falha : emprestimosFalha) {
                writer.println(falha);
            }
        }
        System.out.println("Arquivo emprestimos_falha.txt gerado com " + emprestimosFalha.size() + " registros");
    }
    
    /**
     * Executa o processamento completo do sistema da biblioteca.
     */
    public void executar() {
        try {
            System.out.println("=== Iniciando Sistema da Biblioteca ===");
            
            // Carregar dados
            carregarCatalogo("catalogo.txt");
            carregarMembros("membros.txt");
            
            System.out.println("\n=== Processando Solicitações ===");
            // Processar solicitações
            processarSolicitacoes("solicitacoes.txt");
            
            System.out.println("\n=== Gerando Relatórios ===");
            // Gerar relatórios
            gerarRelatorios();
            
            System.out.println("\n=== Processamento Concluído ===");
            
        } catch (IOException e) {
            System.err.println("Erro ao processar arquivos: " + e.getMessage());
            e.printStackTrace();
        }
    }
}