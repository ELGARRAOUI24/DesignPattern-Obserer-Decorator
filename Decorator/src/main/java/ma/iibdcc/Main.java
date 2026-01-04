package ma.iibdcc;

import ma.iibdcc.composants.Boisson;
import ma.iibdcc.composants.Sumatra;
import ma.iibdcc.decorateurs.Caramel;
import ma.iibdcc.decorateurs.Chocolat;
import ma.iibdcc.decorateurs.Noisette;

public class Main {
    public static void main(String[] args) {
        Boisson boisson;

        boisson = new Sumatra();
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());

        System.out.println("-------------------------------------------");
        boisson = new Chocolat(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());

        System.out.println("-------------------------------------------");
        boisson = new Caramel(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());

        System.out.println("-------------------------------------------");
        boisson = new Noisette(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());

        System.out.println("-------------------------------------------");
        boisson = new Caramel(boisson);
        System.out.println(boisson.getDescription());
        System.out.println(boisson.cout());
    }
}