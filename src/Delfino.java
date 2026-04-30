public class Delfino extends AbstractAnimal {

    protected String specie;

    public Delfino(String verso, String cibo, String specie) {

        super(verso, cibo);

        this.specie = specie;

    }

    public void verso() {

        System.out.println("Questo delfino " + verso);

    }

    public void mangia() {

        System.out.println("Questo delfino mangia " + cibo);

    }

    public void getSpecie() {

        System.out.println("Questo delfino apartiene alla specie " + specie);

    }

}
