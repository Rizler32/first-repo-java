package org.example;

import java.util.ArrayList;

public class Giacomo {
    private String name;
    private String game;
    public Giacomo next0;
    public Giacomo next1;

    public Giacomo() {
        name = null;
        game = null;
        this.next0 = null;
        this.next1 = null;
    }

    public Giacomo(Giacomo next0, Giacomo next1) {
        this.next0 = next0;
        this.next1 = next1;
        name = null;
        game = null;
    }

    public Giacomo(String name, String game) {
        this.name = name;
        this.game = game;
    }

    public Giacomo(Integer roba) {
        this.name = null;
        this.game = roba.toString();
    }

    public void setGiacomo(String name, String game) {
        this.name = name;
        this.game = game;
    }

    public String getGiacomo() {
        return this.name + " " + this.game;
    }

    @Override
    public String toString() {
        return getGiacomo();
    }
}
