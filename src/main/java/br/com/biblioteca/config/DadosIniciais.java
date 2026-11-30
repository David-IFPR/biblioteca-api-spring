package br.com.biblioteca.config;

import br.com.biblioteca.model.Autor;
import br.com.biblioteca.model.Livro;
import br.com.biblioteca.model.Perfil;
import br.com.biblioteca.model.Usuario;
import br.com.biblioteca.repository.AutorRepository;
import br.com.biblioteca.repository.LivroRepository;
import br.com.biblioteca.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DadosIniciais implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final AutorRepository autorRepository;
    private final LivroRepository livroRepository;
    private final PasswordEncoder passwordEncoder;

    public DadosIniciais(UsuarioRepository usuarioRepository,
                         AutorRepository autorRepository,
                         LivroRepository livroRepository,
                         PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.autorRepository = autorRepository;
        this.livroRepository = livroRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (usuarioRepository.count() == 0) {
            Usuario admin = new Usuario(
                    "Administrador",
                    "admin@biblioteca.com",
                    passwordEncoder.encode("admin123"),
                    Perfil.ADMIN
            );
            Usuario aluno = new Usuario(
                    "Aluno",
                    "aluno@biblioteca.com",
                    passwordEncoder.encode("aluno123"),
                    Perfil.COMUM
            );
            usuarioRepository.save(admin);
            usuarioRepository.save(aluno);
        }

        if (autorRepository.count() == 0) {
            Autor machado = autorRepository.save(new Autor("Machado de Assis", "Brasileira"));
            Autor clarice = autorRepository.save(new Autor("Clarice Lispector", "Brasileira"));
            Autor orwell = autorRepository.save(new Autor("George Orwell", "Britânica"));

            livroRepository.save(new Livro(
                    "Dom Casmurro", "978-85-01-01234-5", 1899, "Romance", 3, machado));
            livroRepository.save(new Livro(
                    "Memórias Póstumas de Brás Cubas", "978-85-01-01235-2", 1881, "Romance", 2, machado));
            livroRepository.save(new Livro(
                    "A Hora da Estrela", "978-85-01-04567-8", 1977, "Romance", 4, clarice));
            livroRepository.save(new Livro(
                    "1984", "978-85-359-0277-0", 1949, "Ficção científica", 5, orwell));
            livroRepository.save(new Livro(
                    "A Revolução dos Bichos", "978-85-359-0278-7", 1945, "Sátira", 2, orwell));
        }
    }
}
