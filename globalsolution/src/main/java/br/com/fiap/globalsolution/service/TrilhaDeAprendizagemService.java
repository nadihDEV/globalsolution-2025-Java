package br.com.fiap.globalsolution.service;

import br.com.fiap.globalsolution.exception.RecursoNaoEncontradoException;
import br.com.fiap.globalsolution.model.TrilhaDeAprendizagem;
import br.com.fiap.globalsolution.repository.TrilhaDeAprendizagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TrilhaDeAprendizagemService {

    @Autowired
    private TrilhaDeAprendizagemRepository trilhaRepository;

    public List<TrilhaDeAprendizagem> listarTodas() {
        return trilhaRepository.findAll();
    }

    public TrilhaDeAprendizagem buscarPorId(Long id) {
        return trilhaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Trilha não encontrada com id: " + id));
    }

    public TrilhaDeAprendizagem criar(TrilhaDeAprendizagem trilha) {
        return trilhaRepository.save(trilha);
    }

    public TrilhaDeAprendizagem atualizar(Long id, TrilhaDeAprendizagem trilhaAtualizada) {
        TrilhaDeAprendizagem trilhaExistente = buscarPorId(id);

        trilhaExistente.setNome(trilhaAtualizada.getNome());
        trilhaExistente.setDescricao(trilhaAtualizada.getDescricao());
        trilhaExistente.setNivel(trilhaAtualizada.getNivel());
        trilhaExistente.setCargaHoraria(trilhaAtualizada.getCargaHoraria());
        trilhaExistente.setFocoPrincipal(trilhaAtualizada.getFocoPrincipal());

        return trilhaRepository.save(trilhaExistente);
    }

    public void remover(Long id) {
        TrilhaDeAprendizagem trilha = buscarPorId(id);
        trilhaRepository.delete(trilha);
    }
}