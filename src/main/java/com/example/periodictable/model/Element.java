package com.example.periodictable.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
public class Element {

    @Id
    @JsonProperty("atomic_number")
    private int atomicNumber;

    @JsonProperty("name")
    private String name;

    @JsonProperty("alternative_name")
    private String alternativeName;

    @Transient
    @JsonProperty("group_block")
    private String groupBlock;

    private Integer groupNumber;

    public Element() {
    }

    public Element(int atomicNumber, String name, String alternativeName, String groupBlock, Integer groupNumber) {
        this.atomicNumber = atomicNumber;
        this.name = name;
        this.alternativeName = alternativeName;
        this.groupBlock = groupBlock;
        this.groupNumber = groupNumber;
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

    public String getGroupBlock() {
        return groupBlock;
    }

    public void setGroupBlock(String groupBlock) {
        this.groupBlock = groupBlock;
    }

    public Integer getGroupNumber() {
        return groupNumber;
    }

    public void setGroupNumber(Integer groupNumber) {
        this.groupNumber = groupNumber;
    }
}