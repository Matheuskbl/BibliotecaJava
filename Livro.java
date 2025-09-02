
public class Livro {
    private String titulo;
    private String autor;
    private int ano;
    private boolean disponivel;

    public Livro(String titulo, String autor, int ano) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.disponivel = true;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAno() { return ano; }
    public boolean isDisponivel() { return disponivel; }

    public void emprestar() { this.disponivel = false; }
    public void devolver() { this.disponivel = true; }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (" + ano + ") " +
               (disponivel ? "[Disponível]" : "[Emprestado]");
    }
}