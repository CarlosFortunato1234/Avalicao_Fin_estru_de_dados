
public class Emprestimo {

    String tituloLivro;
    String nomeUsuario;
    String dataEmprestimo;
    String dataDevolucao;

    public Emprestimo(String tituloLivro, String nomeUsuario, String dataEmprestimo) {
        this.tituloLivro = tituloLivro;
        this.nomeUsuario = nomeUsuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = "";
    }

    public void exibirInfo() {
        System.out.println("Livro: " + tituloLivro);
        System.out.println("Usuário: " + nomeUsuario);
        System.out.println("Data do empréstimo: " + dataEmprestimo);

        if (dataDevolucao.equals("")) {
            System.out.println("Devolução: Pendente");
        } else {
            System.out.println("Data da devolução: " + dataDevolucao);
        }
    }
}
