package br.com.biblioteca.controller;

import br.com.biblioteca.dto.EmprestimoRequest;
import br.com.biblioteca.dto.EmprestimoResponse;
import br.com.biblioteca.service.EmprestimoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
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
@RequestMapping
public class EmprestimoController {

    private final EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService) {
        this.emprestimoService = emprestimoService;
    }

    @PostMapping("/emprestimos")
    @ResponseStatus(HttpStatus.CREATED)
    public EmprestimoResponse emprestar(@Valid @RequestBody EmprestimoRequest request) {
        return emprestimoService.emprestar(request);
    }

    @PutMapping("/emprestimos/{id}/devolucao")
    public EmprestimoResponse devolver(@PathVariable Long id) {
        return emprestimoService.devolver(id);
    }

    @GetMapping("/emprestimos")
    public List<EmprestimoResponse> listarTodos() {
        return emprestimoService.listarTodos();
    }

    @GetMapping("/emprestimos/{id}")
    public EmprestimoResponse buscarPorId(@PathVariable Long id) {
        return emprestimoService.buscarPorId(id);
    }

    @GetMapping("/usuarios/{id}/emprestimos")
    public List<EmprestimoResponse> listarPorUsuario(@PathVariable Long id) {
        return emprestimoService.listarPorUsuario(id);
    }
}
