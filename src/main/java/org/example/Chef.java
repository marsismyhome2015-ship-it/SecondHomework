package org.example;

public class Chef implements Cook, Bake, Fry {
    @Override
    public void cooking() {
        System.out.println("Chef is cooking pasta.");}

    public void baking() {
        System.out.println("Chef is baking bread.");
    }

    public void frying() {
        System.out.println("Chef is frying potato.");

    }
}
