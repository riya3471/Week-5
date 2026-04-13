package week5workshop;

interface LivingBeing {
    void specialFeature();
}

class Fish implements LivingBeing {
    public void specialFeature() {
        System.out.println("Fish can breathe underwater using gills and swim efficiently.");
    }
}

class Bird implements LivingBeing {
    public void specialFeature() {
        System.out.println("Birds can fly using wings and have hollow bones.");
    }
}

public class TestApp {
    public static void main(String[] args) {
        LivingBeing f = new Fish();
        LivingBeing b = new Bird();

        f.specialFeature();
        b.specialFeature();
    }
}