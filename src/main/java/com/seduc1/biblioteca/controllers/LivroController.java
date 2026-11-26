package com.seduc1.biblioteca.controllers;

import com.seduc1.biblioteca.entities.Livro;
import com.seduc1.biblioteca.repositories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/livros")
@RestController
public class LivroController {

    @Autowired
    LivroRepository livroRepository;

    @GetMapping
    public List<Livro> mostrar() {
        return livroRepository.findAll();
    }

    @PostMapping
    public Livro add(@RequestBody Livro l){
        return livroRepository.save(l);
    }
}
