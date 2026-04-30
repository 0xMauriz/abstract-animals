public class Cane extends AbstractAnimal {

    protected String razza;

    public Cane(String verso, String cibo, String razza) {

        super(verso, cibo);

        this.razza = razza;

    }

    public void verso() {
        System.out.println(verso);
    }

    public void mangia() {
        System.out.println("Il cane mangia principalmente la " + cibo);
    }

    public void getRazza() {
        System.out.println("Questo cane è un " + razza);
    }

}
