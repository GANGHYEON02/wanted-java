package com.wanted.a_generic.b_use;

public class SnakeFarm <F extends Snake>{

    private F animal;


    public SnakeFarm(F animal) {
        this.animal = animal;
    }

    public F getAnimal() {
        return animal;
    }

    public void setAnimal(F animal) {
        this.animal = animal;
    }
}
