package com.example.biblioteca.service;

import com.example.biblioteca.model.Autor;
import com.example.biblioteca.model.Editora;
import com.example.biblioteca.model.Livro;
import com.example.biblioteca.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@Transactional
public class LivroService {

    private final LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository) {
        this.livroRepository = livroRepository;
    }

    public List<Livro> listarTodos() {
        return livroRepository.findAll();
    }

    public Livro buscarPorId(Long id) {
        Optional<Livro> opt = livroRepository.findById(id);
        return opt.orElseThrow(() -> new EntityNotFoundException("Livro não encontrado com id: " + id));
    }

    public Livro salvar(Livro livro) {
        // Persistir relacionamentos depende do cascade configurado para Editora/Autor
        return livroRepository.save(livro);
    }

    public Livro atualizar(Long id, Livro livroAtualizado) {
        Livro existente = livroRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado com id: " + id));

        existente.setTitulo(livroAtualizado.getTitulo());
        existente.setAnoPublicacao(livroAtualizado.getAnoPublicacao());
        existente.setIsbn(livroAtualizado.getIsbn());
        existente.setPaginas(livroAtualizado.getPaginas());

        Editora newEditora = livroAtualizado.getEditora();
        existente.setEditora(newEditora);

        Set<Autor> newAutores = livroAtualizado.getAutores();
        existente.setAutores(newAutores);

        return livroRepository.save(existente);
    }

    public void deletar(Long id) {
        if (!livroRepository.existsById(id)) {
            throw new EntityNotFoundException("Não é possível deletar: livro não encontrado com id: " + id);
        }
        livroRepository.deleteById(id);
    }
}
