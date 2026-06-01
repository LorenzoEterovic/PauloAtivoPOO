package com.example.biblioteca.service;

import com.example.biblioteca.model.Autor;
import com.example.biblioteca.model.AutorDTO;
import com.example.biblioteca.repository.AutorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public List<Autor> listarTodos() {
        return autorRepository.findAll();
    }

    public Autor buscarPorId(Long id) {
        Optional<Autor> opt = autorRepository.findById(id);
        return opt.orElseThrow(() -> new EntityNotFoundException("Autor não encontrado com id: " + id));
    }

    public Autor salvar(AutorDTO dto) {
        Autor autor = new Autor();
        autor.setNome(dto.nome());
        return autorRepository.save(autor);
    }

    public Autor atualizar(Long id, AutorDTO dto) {
        Autor existente = autorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado com id: " + id));

        existente.setNome(dto.nome());
        return autorRepository.save(existente);
    }

    public void deletar(Long id) {
        if (!autorRepository.existsById(id)) {
            throw new EntityNotFoundException("Autor não encontrado com id: " + id);
        }
        autorRepository.deleteById(id);
    }
}
