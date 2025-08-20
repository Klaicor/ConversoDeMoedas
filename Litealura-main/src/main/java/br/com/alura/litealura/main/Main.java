package br.com.alura.litealura.main;

import br.com.alura.litealura.Model.Autor;
import br.com.alura.litealura.Model.AutorDado;
import br.com.alura.litealura.Model.Livro;
import br.com.alura.litealura.Model.LivroDado;
import br.com.alura.litealura.repository.AutorRepository;
import br.com.alura.litealura.repository.LivroRepository;
import br.com.alura.litealura.service.BuscarDados;
import br.com.alura.litealura.service.ConverterDados;
import jakarta.transaction.Transactional;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private final AutorRepository repositoryAutor;
    private final LivroRepository repositoryLivro;
    private final Scanner in = new Scanner(System.in);
    private final BuscarDados buscar = new BuscarDados();
    private final ConverterDados converter = new ConverterDados();

    public Main(AutorRepository autorRepository, LivroRepository livroRepository) {
        this.repositoryAutor = autorRepository;
        this.repositoryLivro = livroRepository;
    }

    public void main() throws IOException {
        int option = -1;

        while (option != 0) {
            String menu = """
                    --- Menu ---
                    
                    1- Buscar livro por titulo
                    2- listar livros registrados
                    3- listar autores registrados
                    4- listar autores vivos em um determinado ano
                    5- listar livros em um determinado idioma
                    
                    0- Sair
                    """;
            System.out.println(menu);
            System.out.println("Digite a opção desejada: ");
            option = in.nextInt();
            in.nextLine();

            switch (option) {
                case 1:
                    buscarTitulos();
                    break;
                case 2:
                    listarLivros();
                    break;
                case 3:
                    listarAutores();
                    break;
                case 4:
                    listarAutoresPorAno();
                    break;
                case 5:
                    listarAutoresPorIdioma();
                    break;
                case 0:
                    System.out.println("Saindo");
                    break;
                default:
                    System.out.println("Opção não encontrada");
            }
        }
    }

    private void buscarTitulos() {
        System.out.println("Digite o nome do título: ");
        String nomeTitulo = in.nextLine();
        LivroDado livroDado = buscar.buscarLivroPorTitulo(nomeTitulo);

        if (livroDado != null) {
            // Pegar dados do autor
            AutorDado autorDado = livroDado.getAutor();

            // Verificar se o autor já existe no banco
            Autor autorEntity = repositoryAutor.findByNome(autorDado.nome())
                    .orElseGet(() -> {
                        Autor novoAutor = new Autor(
                                autorDado.nome(),
                                autorDado.anoNascimento(),
                                autorDado.anoFalecimento()
                        );
                        return repositoryAutor.save(novoAutor);
                    });

            // Criar o livro usando o autor salvo
            Livro livro = new Livro(
                    livroDado.titulo(),
                    livroDado.getIdioma(),
                    livroDado.download(),
                    autorEntity
            );
            repositoryLivro.save(livro); // salvar o livro

            System.out.println("Livro e autor salvos com sucesso.");
        } else {
            System.out.println("Livro não encontrado.");
        }
    }

    public void listarLivros() {
        List<Livro> livroList = repositoryLivro.findAll();

        if (!livroList.isEmpty()) { // imprimir apenas se houver livros
            livroList.forEach(livro -> System.out.println(livro.toString()));
        } else {
            System.out.println("Nenhum livro encontrado.");
        }
    }

    public void listarAutores() {
        List<Autor> autorList = repositoryAutor.findAll();
        if (!autorList.isEmpty()) {
            autorList.forEach(autor -> System.out.println(autor.toString()));
        }else {
            System.out.println("Nenhum autor encontrado.");
        }
    }

    @Transactional
    public void listarAutoresPorAno() {
        System.out.println("Digite o ano: ");
        int ano = in.nextInt();
        in.nextLine();

        List<Autor> autorList = repositoryAutor.findByAnoFalecimentoLessThanEqual(ano);

        if (!autorList.isEmpty()) {
            autorList.forEach(autor -> System.out.println(autor.getNome()));
        } else {
            System.out.println("Nenhum autor encontrado.");
        }
    }

    public void listarAutoresPorIdioma() {
        String menu = """
                --- Menu ---
                
                es - Espanhol
                en - inglês
                fr - frances
                pt - portugues
                """;
        System.out.println(menu);
        System.out.println("Digite o idioma: ");
        String idioma = in.nextLine();
        List<Autor> autorList = repositoryLivro.findAutoresByIdiomaLivro(idioma);
        if (!autorList.isEmpty()) {
            autorList.forEach(autor -> System.out.println(autor.toString()));
        }else {
            System.out.println("Nenhum autor encontrado.");
        }
    }

}
