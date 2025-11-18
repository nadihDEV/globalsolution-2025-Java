package br.com.fiap.globalsolution.service;

import br.com.fiap.globalsolution.exception.RecursoNaoEncontradoException;
import br.com.fiap.globalsolution.model.Usuario;
import br.com.fiap.globalsolution.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Listar todos
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    // Buscar por ID
    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado com id: " + id));
    }

    // Criar
    public Usuario criar(Usuario usuario) {
        // Adiciona a data de cadastro ao criar
        usuario.setDataCadastro(java.time.LocalDate.now());
        return usuarioRepository.save(usuario);
    }

    // Atualizar
    public Usuario atualizar(Long id, Usuario usuarioAtualizado) {
        Usuario usuarioExistente = buscarPorId(id); // Já dispara 404 se não existir

        // Atualiza os campos
        usuarioExistente.setNome(usuarioAtualizado.getNome());
        usuarioExistente.setEmail(usuarioAtualizado.getEmail());
        usuarioExistente.setAreaAtuacao(usuarioAtualizado.getAreaAtuacao());
        usuarioExistente.setNivelCarreira(usuarioAtualizado.getNivelCarreira());
        // Não atualizamos a data de cadastro

        return usuarioRepository.save(usuarioExistente);
    }

    // Remover
    public void remover(Long id) {
        Usuario usuario = buscarPorId(id); // Já dispara 404 se não existir
        usuarioRepository.delete(usuario);
    }
}