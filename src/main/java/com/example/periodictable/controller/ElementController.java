package com.example.periodictable.controller;

import com.example.periodictable.dto.ElementDetailDTO;
import com.example.periodictable.dto.ElementDto;
import com.example.periodictable.model.Element;
import com.example.periodictable.service.ElementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/elements")
public class ElementController {

    @Autowired
    private ElementService elementService;

    // 1. GET /elements - list all elements (name and atomic number only)
    @GetMapping
    public ResponseEntity<List<ElementDto>> getAllElements() {
        List<Element> allElements = elementService.getAllElements();
        List<ElementDto> result = allElements.stream()
                .map(e -> new ElementDto(e.getAtomicNumber(), e.getName()))
                .toList();
        return ResponseEntity.ok(result);
    }

    // 2. GET /elements/group/{groupNumber} - filter by group
    @GetMapping("/group/{groupNumber}")
    public ResponseEntity<?> getElementsByGroup(@PathVariable int groupNumber) {
        if (groupNumber < 1 || groupNumber > 18) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", "Invalid group number: " + groupNumber));
        }
        List<Element> elements = elementService.getElementsByGroup(groupNumber);
        List<ElementDto> result = elements.stream()
                .map(e -> new ElementDto(e.getAtomicNumber(), e.getName()))
                .toList();
        return ResponseEntity.ok(result);
    }

    // 3. GET /elements/{atomicNumber} - get one element’s details
    @GetMapping("/{atomicNumber}")
    public ResponseEntity<?> getElementDetails(@PathVariable int atomicNumber) {
        Element element = elementService.getElementByAtomicNumber(atomicNumber);
        if (element == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Element not found with atomic number " + atomicNumber));
        }

        ElementDetailDTO dto = new ElementDetailDTO(
                element.getAtomicNumber(),
                element.getName(),
                element.getAlternativeName()
        );

        return ResponseEntity.ok(dto);
    }
}