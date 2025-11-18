package br.com.fiap.globalsolution.repository;

import br.com.fiap.globalsolution.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // JpaRepository já nos dá os métodos:
    // save() (para criar e atualizar)
    // findAll()
    // findById()
    // deleteById()
}