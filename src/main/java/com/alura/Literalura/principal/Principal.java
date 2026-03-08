package com.alura.Literalura.principal;

import com.alura.Literalura.dto.DadosAutor;
import com.alura.Literalura.dto.DadosLivro;
import com.alura.Literalura.dto.DadosResposta;
import com.alura.Literalura.model.Autor;
import com.alura.Literalura.model.Livro;
import com.alura.Literalura.repository.AutorRepository;
import com.alura.Literalura.repository.LivroRepository;
import com.alura.Literalura.service.ConsumoApi;
import com.alura.Literalura.service.ConverteDados;

import java.util.Scanner;

public class Principal {

    private Scanner leitura = new Scanner(System.in);

    private ConsumoApi consumo = new ConsumoApi();
    private ConverteDados conversor = new ConverteDados();

    private LivroRepository livroRepository;
    private AutorRepository autorRepository;

    public Principal(LivroRepository livroRepository, AutorRepository autorRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    public void exibirMenu() {

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("""
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em determinado ano
                    5 - Listar livros por idioma
                    
                    0 - Sair
                    """);

            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {

                case 1:
                    buscarLivro();
                    break;

                case 2:
                    livroRepository.findAll()
                            .forEach(l -> System.out.println(l.getTitulo()));
                    break;

                case 3:
                    autorRepository.findAll()
                            .forEach(a -> System.out.println(a.getNome()));
                    break;

                case 4:
                    System.out.println("Digite o ano:");
                    int ano = leitura.nextInt();
                    leitura.nextLine();

                    autorRepository
                            .findByNascimentoLessThanEqualAndFalecimentoGreaterThanEqual(ano, ano)
                            .forEach(a -> System.out.println(a.getNome()));

                    break;

                case 5:
                    System.out.println("Digite o idioma (ex: en, pt, fr):");
                    String idioma = leitura.nextLine();

                    livroRepository
                            .findByIdioma(idioma)
                            .forEach(l -> System.out.println(l.getTitulo()));

                    break;

                case 0:
                    System.out.println("Encerrando aplicação...");
                    break;

                default:
                    System.out.println("Opção inválida!");

            }
        }
    }

    private void buscarLivro() {

        System.out.println("Digite o nome do livro:");
        var titulo = leitura.nextLine();

        var endereco = "https://gutendex.com/books/?search="
                + titulo.replace(" ", "%20");

        var json = consumo.obterDados(endereco);

        DadosResposta dados = conversor.obterDados(json, DadosResposta.class);

        if (dados.resultados().isEmpty()) {
            System.out.println("Livro não encontrado!");
            return;
        }

        DadosLivro dadosLivro = dados.resultados().get(0);

        DadosAutor dadosAutor = dadosLivro.autores().get(0);

        Autor autor = new Autor(
                dadosAutor.nome(),
                dadosAutor.nascimento(),
                dadosAutor.falecimento()
        );

        autorRepository.save(autor);

        Livro livro = new Livro(
                dadosLivro.titulo(),
                dadosLivro.idiomas().get(0),
                dadosLivro.download().doubleValue(),
                autor
        );

        livroRepository.save(livro);

        System.out.println("Livro salvo com sucesso!");
    }
}