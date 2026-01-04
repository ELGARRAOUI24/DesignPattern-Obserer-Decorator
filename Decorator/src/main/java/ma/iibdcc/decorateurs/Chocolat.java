package ma.iibdcc.decorateurs;

import ma.iibdcc.composants.Boisson;

public class Chocolat extends Decorateur{

    public Chocolat(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + ", Chocolat";
    }

    @Override
    public double cout() {
        return 2 + boisson.cout();
    }
}
