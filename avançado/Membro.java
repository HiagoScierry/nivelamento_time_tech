import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa um membro da biblioteca.
 */
public class Membro {
    private String id;
    private String nome;
    private int limiteEmprestimos;
    private List<Livro> livrosEmprestados;
    
    /**
     * Construtor da classe Membro.
     * 
     * @param id O identificador único do membro
     * @param nome O nome do membro
     * @param limiteEmprestimos O limite máximo de empréstimos simultâneos
     */
    public Membro(String id, String nome, int limiteEmprestimos) {
        this.id = id;
        this.nome = nome;
        this.limiteEmprestimos = limiteEmprestimos;
        this.livrosEmprestados = new ArrayList<>();
    }
    
    // Getters
    public String getId() {
        return id;
    }
    
    public String getNome() {
        return nome;
    }
    
    public int getLimiteEmprestimos() {
        return limiteEmprestimos;
    }
    
    public List<Livro> getLivrosEmprestados() {
        return livrosEmprestados;
    }
    
    /**
     * Verifica se o membro pode fazer mais empréstimos.
     * 
     * @return true se ainda pode emprestar livros, false caso contrário
     */
    public boolean podeEmprestar() {
        return livrosEmprestados.size() < limiteEmprestimos;
    }
    
    /**
     * Adiciona um livro à lista de livros emprestados pelo membro.
     * 
     * @param livro O livro a ser adicionado
     */
    public void adicionarLivroEmprestado(Livro livro) {
        livrosEmprestados.add(livro);
    }
    
    /**
     * Remove um livro da lista de livros emprestados pelo membro.
     * 
     * @param livro O livro a ser removido
     */
    public void removerLivroEmprestado(Livro livro) {
        livrosEmprestados.remove(livro);
    }
    
    @Override
    public String toString() {
        return String.format("Membro{id='%s', nome='%s', limiteEmprestimos=%d, livrosEmprestados=%d}", 
                           id, nome, limiteEmprestimos, livrosEmprestados.size());
    }
}