package com.example.periodictable.dto;

public class ElementDetailDTO {
    private int atomicNumber;
    private String name;
    private String alternativeName;

    public ElementDetailDTO() {
    }

    public ElementDetailDTO(int atomicNumber, String name, String alternativeName) {
        this.atomicNumber = atomicNumber;
        this.name = name;
        this.alternativeName = alternativeName;
    }

    public int getAtomicNumber() {
        return atomicNumber;
    }

    public void setAtomicNumber(int atomicNumber) {
        this.atomicNumber = atomicNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAlternativeName() {
        return alternativeName;
    }

    public void setAlternativeName(String alternativeName) {
        this.alternativeName = alternativeName;
    }
}