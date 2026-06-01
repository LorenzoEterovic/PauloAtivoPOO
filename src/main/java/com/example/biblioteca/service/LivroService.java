package com.example.biblioteca.service;

import com.example.biblioteca.model.Autor;
import com.example.biblioteca.model.Editora;
import com.example.biblioteca.model.Livro;
import com.example.biblioteca.model.LivroDTO;
import com.example.biblioteca.repository.AutorRepository;
import com.example.biblioteca.repository.EditoraRepository;
import com.example.biblioteca.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final EditoraRepository editoraRepository;

    public LivroService(LivroRepository livroRepository, AutorRepository autorRepository, EditoraRepository editoraRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.editoraRepository = editoraRepository;
    }

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public Livro buscarPorId(Long id) {
        Optional<Livro> opt = livroRepository.findById(id);
        return opt.orElseThrow(() -> new EntityNotFoundException("Livro não encontrado com id: " + id));
    }

    public Livro salvar(LivroDTO dto) {
        Livro livro = new Livro();
        livro.setTitulo(dto.titulo());
        livro.setAnoPublicacao(dto.anoPublicacao());
        livro.setIsbn(dto.isbn());
        livro.setPaginas(dto.paginas());

        if (dto.editoraId() != null) {
            Editora editora = editoraRepository.findById(dto.editoraId())
                    .orElseThrow(() -> new EntityNotFoundException("Editora não encontrada com id: " + dto.editoraId()));
            livro.setEditora(editora);
        }

        if (dto.autorIds() != null && !dto.autorIds().isEmpty()) {
            Set<Autor> autores = dto.autorIds().stream()
                    .map(id -> autorRepository.findById(id)
                            .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado com id: " + id)))
                    .collect(Collectors.toSet());
            livro.setAutores(autores);
        }

        return livroRepository.save(livro);
    }

    public Livro atualizar(Long id, LivroDTO dto) {
        Livro existente = livroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado com id: " + id));

        existente.setTitulo(dto.titulo());
        existente.setAnoPublicacao(dto.anoPublicacao());
        existente.setIsbn(dto.isbn());
        existente.setPaginas(dto.paginas());

        if (dto.editoraId() != null) {
            Editora editora = editoraRepository.findById(dto.editoraId())
                    .orElseThrow(() -> new EntityNotFoundException("Editora não encontrada com id: " + dto.editoraId()));
            existente.setEditora(editora);
        } else {
            existente.setEditora(null);
        }

        if (dto.autorIds() != null) {
            Set<Autor> autores = dto.autorIds().stream()
                    .map(aid -> autorRepository.findById(aid)
                            .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado com id: " + aid)))
                    .collect(Collectors.toSet());
            existente.setAutores(autores);
        } else {
            existente.getAutores().clear();
        }

        return livroRepository.save(existente);
    }

    public void deletar(Long id) {
        if (!livroRepository.existsById(id)) {
            throw new EntityNotFoundException("Não é possível deletar: livro não encontrado com id: " + id);
        }
        livroRepository.deleteById(id);
    }
}
