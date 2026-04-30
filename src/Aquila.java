public class Aquila extends AbstractAnimal implements IVolante {

    protected String specie;

    public Aquila(String verso, String cibo, String specie) {
        super(verso, cibo);

        this.specie = specie;

    }

    public void verso() {

        System.out.println("L'aquila fa' " + verso);

    }

    public void mangia() {

        System.out.println("L'aquila mangia " + cibo);

    }

    public void getSpecie() {

        System.out.println("Questa aquila appartiene alla specie " + specie);

    }

    public void vola() {

        System.out.println("Sto' volando!!!");

    }

}
