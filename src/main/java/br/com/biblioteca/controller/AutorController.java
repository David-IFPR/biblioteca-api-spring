package br.com.biblioteca.controller;

import br.com.biblioteca.dto.AutorRequest;
import br.com.biblioteca.dto.AutorResponse;
import br.com.biblioteca.dto.LivroResponse;
import br.com.biblioteca.service.AutorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AutorResponse salvar(@Valid @RequestBody AutorRequest request) {
        return autorService.salvar(request);
    }

    @GetMapping
    public List<AutorResponse> listarTodos() {
        return autorService.listarTodos();
    }

    @GetMapping("/{id}")
    public AutorResponse buscarPorId(@PathVariable Long id) {
        return autorService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public AutorResponse atualizar(@PathVariable Long id, @Valid @RequestBody AutorRequest request) {
        return autorService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        autorService.excluir(id);
    }

    @GetMapping("/{id}/livros")
    public List<LivroResponse> listarLivrosDoAutor(@PathVariable Long id) {
        return autorService.listarLivrosDoAutor(id);
    }
}
