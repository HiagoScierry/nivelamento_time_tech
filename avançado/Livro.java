/**
 * Classe que representa um livro no sistema da biblioteca.
 */
public class Livro {
    private String id;
    private String titulo;
    private String autor;
    private boolean estaEmprestado;
    
    /**
     * Construtor da classe Livro.
     * 
     * @param id O identificador único do livro
     * @param titulo O título do livro
     * @param autor O autor do livro
     */
    public Livro(String id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.estaEmprestado = false; // Por padrão, o livro não está emprestado
    }
    
    // Getters
    public String getId() {
        return id;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getAutor() {
        return autor;
    }
    
    public boolean isEstaEmprestado() {
        return estaEmprestado;
    }
    
    // Setters
    public void setEstaEmprestado(boolean estaEmprestado) {
        this.estaEmprestado = estaEmprestado;
    }
    
    @Override
    public String toString() {
        return String.format("Livro{id='%s', titulo='%s', autor='%s', estaEmprestado=%s}", 
                           id, titulo, autor, estaEmprestado);
    }
}