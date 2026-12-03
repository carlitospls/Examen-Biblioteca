package es.daw.bibliotecajdbc.repository;

import es.daw.bibliotecajdbc.model.Autor;

import java.util.List;

public interface AutorRepository extends GenericRepository<Autor, Integer> {

    public List<Autor> mostrarEstadisticas();
}
