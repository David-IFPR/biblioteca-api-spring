package br.com.biblioteca.service;

import br.com.biblioteca.dto.AutorRequest;
import br.com.biblioteca.dto.AutorResponse;
import br.com.biblioteca.dto.LivroResponse;
import br.com.biblioteca.exception.RecursoNaoEncontradoException;
import br.com.biblioteca.exception.RegraNegocioException;
import br.com.biblioteca.model.Autor;
import br.com.biblioteca.repository.AutorRepository;
import br.com.biblioteca.repository.LivroRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;
    private final LivroRepository livroRepository;

    public AutorService(AutorRepository autorRepository, LivroRepository livroRepository) {
        this.autorRepository = autorRepository;
        this.livroRepository = livroRepository;
    }

    public AutorResponse salvar(AutorRequest request) {
        Autor autor = new Autor(request.nome(), request.nacionalidade());
        autor = autorRepository.save(autor);
        return AutorResponse.from(autor);
    }

    public List<AutorResponse> listarTodos() {
        List<Autor> autores = autorRepository.findAll();
        List<AutorResponse> resposta = new ArrayList<>();
        for (Autor autor : autores) {
            resposta.add(AutorResponse.from(autor));
        }
        return resposta;
    }

    public AutorResponse buscarPorId(Long id) {
        Autor autor = buscarEntidadePorId(id);
        return AutorResponse.from(autor);
    }

    public AutorResponse atualizar(Long id, AutorRequest request) {
        Autor autor = buscarEntidadePorId(id);
        autor.setNome(request.nome());
        autor.setNacionalidade(request.nacionalidade());
        autor = autorRepository.save(autor);
        return AutorResponse.from(autor);
    }

    public void excluir(Long id) {
        Autor autor = buscarEntidadePorId(id);
        if (livroRepository.existsByAutorId(autor.getId())) {
            throw new RegraNegocioException("Não é possível excluir autor que possui livros");
        }
        autorRepository.delete(autor);
    }

    public List<LivroResponse> listarLivrosDoAutor(Long id) {
        Autor autor = buscarEntidadePorId(id);
        List<LivroResponse> resposta = new ArrayList<>();
        for (var livro : livroRepository.findByAutorId(autor.getId())) {
            resposta.add(LivroResponse.from(livro));
        }
        return resposta;
    }

    public Autor buscarEntidadePorId(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Autor não encontrado"));
    }
}
