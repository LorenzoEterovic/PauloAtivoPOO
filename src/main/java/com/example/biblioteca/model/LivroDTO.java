package com.example.biblioteca.model;

import java.util.Set;

public record LivroDTO(
        String titulo,
        Integer anoPublicacao,
        String isbn,
        Integer paginas,
        Long editoraId,
        Set<Long> autorIds
) {
}
