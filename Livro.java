
public class Livro {

    String titulo;
    String autor;
    int anoPublicacao;
    boolean emprestado;

    public Livro(String titulo, String autor, int anoPublicacao, boolean emprestado) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.emprestado = emprestado;
    }

    public void exibirInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Ano de publicação: " + anoPublicacao);

        if (emprestado) {
            System.out.println("Situação: Emprestado");
        } else {
            System.out.println("Situação: Disponível");
        }
    }
}
