public abstract class AbstractAnimal {

    protected String verso;
    protected String cibo;

    public AbstractAnimal(String verso, String cibo) {

        this.verso = verso;
        this.cibo = cibo;

    }

    public void dormi() {

        System.out.println("Zzzzzzzzz");

    }

    public abstract void verso();

    public abstract void mangia();

}
