package br.com.biblioteca.service;

import br.com.biblioteca.dto.LivroRequest;
import br.com.biblioteca.dto.LivroResponse;
import br.com.biblioteca.exception.RecursoNaoEncontradoException;
import br.com.biblioteca.exception.RegraNegocioException;
import br.com.biblioteca.model.Autor;
import br.com.biblioteca.model.Livro;
import br.com.biblioteca.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorService autorService;

    public LivroService(LivroRepository livroRepository, AutorService autorService) {
        this.livroRepository = livroRepository;
        this.autorService = autorService;
    }

    public LivroResponse salvar(LivroRequest request) {
        Optional<Livro> livroComMesmoIsbn = livroRepository.findByIsbn(request.isbn());
        if (livroComMesmoIsbn.isPresent()) {
            throw new RegraNegocioException("Já existe livro com este ISBN");
        }

        Autor autor = autorService.buscarEntidadePorId(request.autorId());

        Livro livro = new Livro(
                request.titulo(),
                request.isbn(),
                request.anoPublicacao(),
                request.genero(),
                request.quantidadeDisponivel(),
                autor
        );

        livro = livroRepository.save(livro);
        return LivroResponse.from(livro);
    }

    public List<LivroResponse> buscarComFiltros(String titulo, String genero, String autor, Boolean disponivel) {
        List<Livro> livros = livroRepository.buscarComFiltros(titulo, genero, autor, disponivel);
        List<LivroResponse> resposta = new ArrayList<>();
        for (Livro livro : livros) {
            resposta.add(LivroResponse.from(livro));
        }
        return resposta;
    }

    public LivroResponse buscarPorId(Long id) {
        Livro livro = buscarEntidadePorId(id);
        return LivroResponse.from(livro);
    }

    public LivroResponse atualizar(Long id, LivroRequest request) {
        Livro livro = buscarEntidadePorId(id);

        Optional<Livro> livroComMesmoIsbn = livroRepository.findByIsbn(request.isbn());
        if (livroComMesmoIsbn.isPresent() && !livroComMesmoIsbn.get().getId().equals(id)) {
            throw new RegraNegocioException("Já existe livro com este ISBN");
        }

        Autor autor = autorService.buscarEntidadePorId(request.autorId());

        livro.setTitulo(request.titulo());
        livro.setIsbn(request.isbn());
        livro.setAnoPublicacao(request.anoPublicacao());
        livro.setGenero(request.genero());
        livro.setQuantidadeDisponivel(request.quantidadeDisponivel());
        livro.setAutor(autor);

        livro = livroRepository.save(livro);
        return LivroResponse.from(livro);
    }

    public void excluir(Long id) {
        Livro livro = buscarEntidadePorId(id);
        livroRepository.delete(livro);
    }

    public Livro buscarEntidadePorId(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Livro não encontrado"));
    }
}
