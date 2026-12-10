
import java.util.ArrayList;
import java.util.Scanner;

public class Biblioteca {

    public static void main(String[] args) {

        Scanner lerBiblioteca = new Scanner(System.in);
        // aqui é onde eu vou arrumar os livros cadastrados e tambem vou arrumar os registros de emprestimos, coloquei o nome como estante
        ArrayList<Livro> estante = new ArrayList<>();
        ArrayList<Emprestimo> cadernoEmprestimos = new ArrayList<>();

        int opt = -1;

        do { //esse do faz com q o menu fique sendo exibido enquanto o usuário n digitar 0
            System.out.println("============ SISTEMA DE EMPRÉSTIMO DE LIVROS ============");
            System.out.println("0 - Sair");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Realizar empréstimo");
            System.out.println("3 - Realizar devolução");
            System.out.println("4 - Listar livros disponíveis e emprestados");
            System.out.println("5 - Histórico de empréstimos e devoluções");
            System.out.println("DIGITE UMA OPÇÃO:");
            opt = lerBiblioteca.nextInt();
            lerBiblioteca.nextLine();

            switch (opt) {
                case 0:
                    System.out.println("ATÉ MAIS!");
                    break;

                case 1: //INICIO DO CASE DE CADASTRO DE LIVROS
                    // Cadastro de livros
                    System.out.println("Digite o título do livro:");
                    String tituloCadastro = lerBiblioteca.nextLine();

                    if (tituloCadastro.equals("")) {
                        System.out.println("O título não pode estar vazio!");
                        break;
                    }
// AQUI É ONDE EU FAÇO A VERIFICAÇÕA SE TEM ALGUM LIVRO CADASTRADO COM ESSE TITULO
                    if (buscarLivro(estante, tituloCadastro) != null) {
                        System.out.println("Já existe um livro com esse título!");
                        break;
                    }

                    System.out.println("Digite o autor do livro:");
                    String autorCadastro = lerBiblioteca.nextLine();
                    System.out.println("Digite o ano de publicação:");
                    int anoCadastro = lerBiblioteca.nextInt();
                    lerBiblioteca.nextLine();

                    if (autorCadastro.equals("") || anoCadastro <= 0) {
                        System.out.println("Autor ou ano de publicação inválido!");
                        break;
                    }
// ADD o livro na lista e já realizo a ordenação pelo titulo
                    estante.add(new Livro(tituloCadastro, autorCadastro, anoCadastro, false));
                    bubbleSort(estante);
                    System.out.println("Livro cadastrado com sucesso!");
                    break;

                case 2:
                    // Empréstimo de livros
                    System.out.println("Digite o título do livro que deseja emprestar:");
                    String tituloEmprestimo = lerBiblioteca.nextLine();
                    Livro livroEscolhido = buscarLivro(estante, tituloEmprestimo);

                    if (livroEscolhido == null) {
                        System.out.println("Livro não encontrado!");
                        break;
                    }

                    if (livroEscolhido.emprestado) {
                        System.out.println("Esse livro já está emprestado!");
                        break;
                    }

                    System.out.println("Digite o nome do usuário:");
                    String leitor = lerBiblioteca.nextLine();
                    System.out.println("Digite a data do empréstimo (dd/mm/aaaa):");
                    String diaEmprestimo = lerBiblioteca.nextLine();

                    if (leitor.equals("") || diaEmprestimo.equals("")) {
                        System.out.println("Preencha o nome e a data do empréstimo!");
                        break;
                    }

                    cadernoEmprestimos.add(new Emprestimo(livroEscolhido.titulo, leitor, diaEmprestimo)); // registro o emprestimo na lista e altero a situacao do livro para emprestado
                    livroEscolhido.emprestado = true;
                    System.out.println("Empréstimo realizado com sucesso!");
                    break;

                case 3:
                    // Devolução de livros
                    System.out.println("Digite o título do livro que deseja devolver:");
                    String tituloDevolucao = lerBiblioteca.nextLine();
                    Livro livroDevolvido = buscarLivro(estante, tituloDevolucao);

                    if (livroDevolvido == null) {
                        System.out.println("Livro não encontrado!");
                        break;
                    }

                    if (!livroDevolvido.emprestado) {
                        System.out.println("Esse livro não está emprestado!");
                        break;
                    }

                    System.out.println("Digite a data da devolução (dd/mm/aaaa):");
                    String diaDevolucao = lerBiblioteca.nextLine();

                    if (diaDevolucao.equals("")) {
                        System.out.println("Informe a data da devolução!");
                        break;
                    }

                    // Procura o empréstimo que ainda não possui data de devolução.
                    for (int posRegistro = 0; posRegistro < cadernoEmprestimos.size(); posRegistro++) {
                        Emprestimo ficha = cadernoEmprestimos.get(posRegistro);

                        if (ficha.tituloLivro.equals(livroDevolvido.titulo) && ficha.dataDevolucao.equals("")) {
                            ficha.dataDevolucao = diaDevolucao;
                            livroDevolvido.emprestado = false;
                            System.out.println("Devolução realizada com sucesso!");
                            break;
                        }
                    }
                    break;

                case 4:
                    // A estante já está ordenada pelo título.
                    listarLivros(estante, false);
                    listarLivros(estante, true);
                    break;

                case 5:
                    System.out.println("============ HISTÓRICO DE EMPRÉSTIMOS ============");

                    if (cadernoEmprestimos.size() == 0) {
                        System.out.println("Nenhum empréstimo registrado!");
                        break;
                    }

                    for (int posRegistro = 0; posRegistro < cadernoEmprestimos.size(); posRegistro++) {
                        cadernoEmprestimos.get(posRegistro).exibirInfo();
                        System.out.println("----------------------------------------");
                    }
                    break;

                default:
                    System.out.println("OPÇÃO INVÁLIDA!");
                    break;
            }
        } while (opt != 0);

        lerBiblioteca.close();
    }

    // Busca pelo título percorrendo a lista de livros.
    public static Livro buscarLivro(ArrayList<Livro> estante, String tituloBusca) {
        for (int posEstante = 0; posEstante < estante.size(); posEstante++) {
            Livro livroDaVez = estante.get(posEstante);

            // Adaptação: compara os títulos sem diferenciar maiúsculas de minúsculas.
            if (livroDaVez.titulo.compareToIgnoreCase(tituloBusca) == 0) {
                return livroDaVez;
            }
        }
        return null;
    }

    // AQUI É ONDE VOU FAZER A CHAMADA DO BUBBLE SORT, VOU COMPARAR OS TIUTULOS DOS LIVROS E TROCA ELES DE ACORDO COM A POSIÇÃO CASO ESTEJAM FORA DE ORDEM ALFABÉTICA
    public static void bubbleSort(ArrayList<Livro> estante) {
        int qtdeLivros = estante.size();

        for (int passada = 0; passada < qtdeLivros - 1; passada++) { //o primeiro for controla as passadas e o segundo percorre livro realizando as comparacoes
            for (int posLivro = 0; posLivro < qtdeLivros - passada - 1; posLivro++) {
                Livro livroAtual = estante.get(posLivro);
                Livro proximoLivro = estante.get(posLivro + 1);

                // Adaptação: comparação de textos em vez de números.
                if (livroAtual.titulo.compareToIgnoreCase(proximoLivro.titulo) > 0) { //to comparando o titulo do livro atual com o proximo, n diferencia letas maisculas e minusculas
                    estante.set(posLivro, proximoLivro); // c tiver fora de ordem alfabetica, faço a troca da posição dos livros
                    estante.set(posLivro + 1, livroAtual);
                }
            }
        }
    }

    public static void listarLivros(ArrayList<Livro> estante, boolean emprestado) {
        if (emprestado) {
            System.out.println("============ LIVROS EMPRESTADOS ============");
        } else {
            System.out.println("============ LIVROS DISPONÍVEIS ============");
        }

        int qtdeExibida = 0;

        for (int posEstante = 0; posEstante < estante.size(); posEstante++) {
            Livro livroDaVez = estante.get(posEstante);

            if (livroDaVez.emprestado == emprestado) {
                livroDaVez.exibirInfo();
                System.out.println("----------------------------------------");
                qtdeExibida++;
            }
        }

        if (qtdeExibida == 0) {
            System.out.println("Nenhum livro nessa situação!");
        }
    }
}
