package com.javanauta.cadastro_ditadura.business;

import com.javanauta.cadastro_ditadura.infrastructure.entitys.Ditadura;
import com.javanauta.cadastro_ditadura.infrastructure.repository.DitaduraRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DitaduraService {

    private final DitaduraRepository repository;

    public DitaduraService(DitaduraRepository repository) {
        this.repository = repository;
    }

    public List<Ditadura> listarTodosMisseis() {
        return repository.findAll();
    }

    public void salvarDitadura(Ditadura ditadura){
        repository.saveAndFlush(ditadura);
    }

    public Ditadura buscarDitaduraPorNome(String nome){

        return repository.findByNome(nome).orElseThrow(
                () -> new RuntimeException("Nome não encontrado")
        );
    }

    public void deletarDitaduraPorNome(String nome){
        repository.deleteByNome(nome);
    }

    public void atualizarDitaduraPorId(Integer id, Ditadura ditadura){
        Ditadura ditaduraEntity = repository.findById(id).orElseThrow(() ->
                new RuntimeException("Ditadura não encontrado"));

        // Corrected update logic
        Ditadura ditaduraAtualizado = Ditadura.builder()
                .id(ditaduraEntity.getId()) // Keep the original ID
                .nome(ditadura.getNome() != null ? ditadura.getNome() : ditaduraEntity.getNome())
                .pais(ditadura.getPais() != null ? ditadura.getPais() : ditaduraEntity.getPais())
                .lider(ditadura.getLider() != null ? ditadura.getLider() : ditaduraEntity.getLider())
                .build();

        repository.saveAndFlush(ditaduraAtualizado);
    }
}
