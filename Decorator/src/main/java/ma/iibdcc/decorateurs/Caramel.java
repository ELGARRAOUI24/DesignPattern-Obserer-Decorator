package ma.iibdcc.decorateurs;

import ma.iibdcc.composants.Boisson;

public class Caramel extends Decorateur{

    public Caramel(Boisson boisson) {
        super(boisson);
    }

    @Override
    public String getDescription() {
        return boisson.getDescription() + ", Caramel";
    }

    @Override
    public double cout() {
        return 3 + boisson.cout();
    }
}
