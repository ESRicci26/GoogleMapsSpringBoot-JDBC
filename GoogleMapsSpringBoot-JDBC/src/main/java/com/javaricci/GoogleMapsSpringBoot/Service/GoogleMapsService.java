package com.javaricci.GoogleMapsSpringBoot.Service;

import com.javaricci.GoogleMapsSpringBoot.Model.GoogleMaps;
import com.javaricci.GoogleMapsSpringBoot.Repository.GoogleMapsRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GoogleMapsService {

    private final GoogleMapsRepository repository;

    public GoogleMapsService(GoogleMapsRepository repository) {
        this.repository = repository;
    }

    public List<GoogleMaps> listar() {
        return repository.findAll();
    }

    public GoogleMaps buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void salvar(GoogleMaps g) {
        if (g.getId() == null) {
            repository.inserir(g);
        } else {
            repository.alterar(g);
        }
    }

    public void excluir(Long id) {
        repository.deletar(id);
    }
}
