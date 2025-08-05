package com.example.periodictable.service;

import com.example.periodictable.model.Element;
import com.example.periodictable.repository.ElementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ElementService {

    @Autowired
    private ElementRepository elementRepo;

    public List<Element> getAllElements() {
        return elementRepo.findAll();
    }

    public List<Element> getElementsByGroup(int groupNumber) {
        return elementRepo.findByGroupNumber(groupNumber);
    }

    public Element getElementByAtomicNumber(int atomicNumber) {
        return elementRepo.findById(atomicNumber).orElse(null);
    }
}