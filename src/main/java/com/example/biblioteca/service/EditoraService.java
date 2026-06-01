package com.example.biblioteca.service;

import com.example.biblioteca.model.Editora;
import com.example.biblioteca.model.EditoraDTO;
import com.example.biblioteca.repository.EditoraRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EditoraService {

    private final EditoraRepository editoraRepository;

    public EditoraService(EditoraRepository editoraRepository) {
        this.editoraRepository = editoraRepository;
    }

    public List<Editora> listarTodos() {
        return editoraRepository.findAll();
    }

    public Editora buscarPorId(Long id) {
        Optional<Editora> opt = editoraRepository.findById(id);
        return opt.orElseThrow(() -> new EntityNotFoundException("Editora não encontrada com id: " + id));
    }

    public Editora salvar(EditoraDTO dto) {
        Editora editora = new Editora();
        editora.setNome(dto.nome());
        editora.setCidade(dto.cidade());
        return editoraRepository.save(editora);
    }

    public Editora atualizar(Long id, EditoraDTO dto) {
        Editora existente = editoraRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Editora não encontrada com id: " + id));

        existente.setNome(dto.nome());
        existente.setCidade(dto.cidade());
        return editoraRepository.save(existente);
    }

    public void deletar(Long id) {
        if (!editoraRepository.existsById(id)) {
            throw new EntityNotFoundException("Editora não encontrada com id: " + id);
        }
        editoraRepository.deleteById(id);
    }
}
