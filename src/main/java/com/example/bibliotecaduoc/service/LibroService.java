package com.example.bibliotecaduoc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bibliotecaduoc.model.Libro;
import com.example.bibliotecaduoc.repository.LibroRepository;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> getLibros(){
        return libroRepository.obteneLibros();
    }
    
    public Libro saveLibro(Libro libro){
        return libroRepository.guardar(libro);
    }

    public Libro getLibroId(int id){
        return libroRepository.buscarPorId(id);
    }

    public Libro updateLibro(Libro libro){
        return libroRepository.actualizar(libro);
    }

    public String deleteLibro(int id){
        libroRepository.eliminar(id);
        return "libro eliminado";
    }

     public int totalLibros(){
        return libroRepository.totalLibros();
    }

    public Libro getLibriIsbn(String isbn){
        return libroRepository.buscarPorIsbn(isbn);
    }

    //****CLASE 19-03-2026 ******/
    public int getCantidadLibrosPorAgno(int agno)
    {
        return libroRepository.contarLibrosPorAgno(agno);
    }

    public List<Libro> getLibrosPorAutor(String autor)
    {
        return libroRepository.buscarPorAutor(autor);
    }

    public Libro getLibroMasAntiguo(){
        return libroRepository.buscarLibroMasAntiguo();
    }

    public Libro getLibroMasNuevo(){
        return libroRepository.buscarLibroMasNuevo();
    }

    public List<Libro> getLibrosOrdenadosPorAgno()
    {
        return libroRepository.listarLibrosOrdenandosPorAgno();
    }


}
