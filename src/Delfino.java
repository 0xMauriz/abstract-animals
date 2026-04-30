public class Delfino extends AbstractAnimal implements INuotante {

    protected String specie;

    public Delfino(String verso, String cibo, String specie) {

        super(verso, cibo);

        this.specie = specie;

    }

    public void verso() {

        System.out.println("Il delfino fa' " + verso);

    }

    public void mangia() {

        System.out.println("Il delfino mangia " + cibo);

    }

    public void getSpecie() {

        System.out.println("Questo delfino appartiene alla specie " + specie);

    }

    public void nuota() {

        System.out.println("Sto' nuotando!!!");

    }

}
