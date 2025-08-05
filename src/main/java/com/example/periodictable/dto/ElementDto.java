package com.example.periodictable.dto;

public class ElementDto {
    private int atomicNumber;
    private String name;

    public ElementDto() {
    }

    public ElementDto(int atomicNumber, String name) {
        this.atomicNumber = atomicNumber;
        this.name = name;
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
}
