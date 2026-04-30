public class Passerotto extends AbstractAnimal implements IVolante {

    protected String specie;

    public Passerotto(String verso, String cibo, String specie) {
        super(verso, cibo);

        this.specie = specie;

    }

    public void verso() {

        System.out.println("Il passerotto fa' " + verso);

    }

    public void mangia() {

        System.out.println("Il passerotto mangia" + cibo);

    }

    public void getSpecie() {

        System.out.println("La specie di questo passerotto e' " + specie);

    }

    public void vola() {

        System.out.println("Sto' volando!!!");

    }

}
