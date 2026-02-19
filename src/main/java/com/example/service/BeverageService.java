package com.example.service;

import com.example.repository.BeverageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BeverageService {

    private final BeverageRepository repository;

    @Autowired
    public BeverageService(BeverageRepository repository) {
        this.repository = repository;
    }

    public void printData() {
        System.out.println(repository.findAll());
    }
}