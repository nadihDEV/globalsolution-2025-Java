package br.com.fiap.globalsolution.repository;

import br.com.fiap.globalsolution.model.TrilhaDeAprendizagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TrilhaDeAprendizagemRepository extends JpaRepository<TrilhaDeAprendizagem, Long> {
    // Métodos CRUD já incluídos pelo JpaRepository
}