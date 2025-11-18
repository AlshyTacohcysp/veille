package com.veille.models;

public class Personne {
    private String nomPrenoms;
    private String codeInfo;
    private String classe;
    private String parents;
    private String age;
    private String domicile;

    // Constructeurs, getters et setters
    public Personne() {}

    public Personne(String nomPrenoms, String codeInfo, String classe, String parents, String age, String domicile) {
        this.nomPrenoms = nomPrenoms;
        this.codeInfo = codeInfo;
        this.classe = classe;
        this.parents = parents;
        this.age = age;
        this.domicile = domicile;
    }

    // Getters et setters
    // ...
}