package com.example.application.services;

import com.example.application.data.Bookstorecustomers;
import com.example.application.data.BookstorecustomersRepository;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
public class BookstorecustomersService {

    private final BookstorecustomersRepository repository;

    public BookstorecustomersService(BookstorecustomersRepository repository) {
        this.repository = repository;
    }

    public Optional<Bookstorecustomers> get(Long id) {
        return repository.findById(id);
    }

    public Bookstorecustomers save(Bookstorecustomers entity) {
        return repository.save(entity);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public Page<Bookstorecustomers> list(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Page<Bookstorecustomers> list(Pageable pageable, Specification<Bookstorecustomers> filter) {
        return repository.findAll(filter, pageable);
    }

    public int count() {
        return (int) repository.count();
    }

}
