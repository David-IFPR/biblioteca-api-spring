package br.com.biblioteca.service;

import br.com.biblioteca.dto.EmprestimoRequest;
import br.com.biblioteca.dto.EmprestimoResponse;
import br.com.biblioteca.exception.RecursoNaoEncontradoException;
import br.com.biblioteca.exception.RegraNegocioException;
import br.com.biblioteca.model.Emprestimo;
import br.com.biblioteca.model.Livro;
import br.com.biblioteca.model.Perfil;
import br.com.biblioteca.model.Usuario;
import br.com.biblioteca.repository.EmprestimoRepository;
import br.com.biblioteca.security.AutenticacaoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final UsuarioService usuarioService;
    private final LivroService livroService;
    private final AutenticacaoService autenticacaoService;

    public EmprestimoService(EmprestimoRepository emprestimoRepository,
                             UsuarioService usuarioService,
                             LivroService livroService,
                             AutenticacaoService autenticacaoService) {
        this.emprestimoRepository = emprestimoRepository;
        this.usuarioService = usuarioService;
        this.livroService = livroService;
        this.autenticacaoService = autenticacaoService;
    }

    @Transactional
    public EmprestimoResponse emprestar(EmprestimoRequest request) {
        Usuario logado = autenticacaoService.getUsuarioLogado();

        if (logado.getPerfil() == Perfil.COMUM
                && !logado.getId().equals(request.usuarioId())) {
            throw new RegraNegocioException("Só é permitido emprestar para o próprio usuário");
        }

        Usuario usuario = usuarioService.buscarEntidadePorId(request.usuarioId());
        Livro livro = livroService.buscarEntidadePorId(request.livroId());

        if (livro.getQuantidadeDisponivel() <= 0) {
            throw new RegraNegocioException("Livro sem exemplares disponíveis");
        }

        long emprestimosAbertos = emprestimoRepository
                .countByUsuarioIdAndDataDevolucaoIsNull(usuario.getId());
        if (emprestimosAbertos >= 3) {
            throw new RegraNegocioException("Usuário já possui 3 empréstimos em aberto");
        }

        LocalDate dataEmprestimo = LocalDate.now();
        LocalDate dataPrevista = dataEmprestimo.plusDays(14);

        Emprestimo emprestimo = new Emprestimo(usuario, livro, dataEmprestimo, dataPrevista);

        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() - 1);

        emprestimo = emprestimoRepository.save(emprestimo);
        return EmprestimoResponse.from(emprestimo);
    }

    @Transactional
    public EmprestimoResponse devolver(Long id) {
        Emprestimo emprestimo = buscarEntidadePorId(id);
        validarAcessoAoEmprestimo(emprestimo);

        if (emprestimo.getDataDevolucao() != null) {
            throw new RegraNegocioException("Empréstimo já foi devolvido");
        }

        emprestimo.setDataDevolucao(LocalDate.now());

        Livro livro = emprestimo.getLivro();
        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() + 1);

        emprestimo = emprestimoRepository.save(emprestimo);
        return EmprestimoResponse.from(emprestimo);
    }

    public List<EmprestimoResponse> listarTodos() {
        List<Emprestimo> emprestimos = emprestimoRepository.findAll();
        List<EmprestimoResponse> resposta = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos) {
            resposta.add(EmprestimoResponse.from(emprestimo));
        }
        return resposta;
    }

    public EmprestimoResponse buscarPorId(Long id) {
        Emprestimo emprestimo = buscarEntidadePorId(id);
        validarAcessoAoEmprestimo(emprestimo);
        return EmprestimoResponse.from(emprestimo);
    }

    public List<EmprestimoResponse> listarPorUsuario(Long usuarioId) {
        Usuario logado = autenticacaoService.getUsuarioLogado();
        if (logado.getPerfil() == Perfil.COMUM && !logado.getId().equals(usuarioId)) {
            throw new RegraNegocioException("Só é permitido consultar os próprios empréstimos");
        }

        usuarioService.buscarEntidadePorId(usuarioId);
        List<Emprestimo> emprestimos = emprestimoRepository.findByUsuarioId(usuarioId);
        List<EmprestimoResponse> resposta = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos) {
            resposta.add(EmprestimoResponse.from(emprestimo));
        }
        return resposta;
    }

    private void validarAcessoAoEmprestimo(Emprestimo emprestimo) {
        Usuario logado = autenticacaoService.getUsuarioLogado();
        if (logado.getPerfil() == Perfil.COMUM
                && !emprestimo.getUsuario().getId().equals(logado.getId())) {
            throw new RegraNegocioException("Só é permitido acessar os próprios empréstimos");
        }
    }

    private Emprestimo buscarEntidadePorId(Long id) {
        return emprestimoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Empréstimo não encontrado"));
    }
}
