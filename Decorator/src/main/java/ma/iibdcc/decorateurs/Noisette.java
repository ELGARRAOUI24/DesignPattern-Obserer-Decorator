package ma.iibdcc.decorateurs;

import ma.iibdcc.composants.Boisson;

public class Noisette extends Decorateur{

    public Noisette(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + ", Noisette";
    }

    @Override
    public double cout() {
        return 3.5 + boisson.cout();
    }
}
